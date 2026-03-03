package com.example.inprideexchange.AppScreens.UserReg

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.componets.UpgradedToolBar.BaseNoToolBarSmoothLayout
import com.example.inprideexchange.componets.UpgradedToolBar.PremiumProgressDialog
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.cameracomponets.CameraPreview
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.google.mlkit.vision.face.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.Executors

// ==========================================================
// MAIN ENTRY
// ==========================================================

@Composable
fun FaceVerification(themeViewModel: ThemeViewModel) {

    val context = LocalContext.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission = granted
    }

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            launcher.launch(Manifest.permission.CAMERA)
        }
    }

    if (!hasCameraPermission) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Camera permission required")
        }
        return
    }

    CameraContent(themeViewModel)
}

// ==========================================================
// LIVENESS STATES
// ==========================================================

private enum class LivenessState {
    BLINK, SMILE, ZOOM_AWAY, ZOOM_FORWARD, COMPLETED
}

// ==========================================================
// CAMERA CONTENT
// ==========================================================

@Composable
private fun CameraContent(themeViewModel: ThemeViewModel) {

    val context = LocalContext.current
    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }
    val coroutineScope = rememberCoroutineScope() // ✅ Coroutine scope for launching tasks

    var isLoading by remember { mutableStateOf(false) }
    var currentState by remember { mutableStateOf(LivenessState.BLINK) }
    var instructionText by remember { mutableStateOf("Please blink your eyes") }
    var initialFaceSize by remember { mutableStateOf<Float?>(null) }
    var isZoomAwayDetected by remember { mutableStateOf(false) }

    // ======================================================
    // CLEANUP (PRODUCTION CRITICAL)
    // ======================================================

    val faceDetector = remember {
        val options = FaceDetectorOptions.Builder()
            .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_FAST)
            .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_ALL)
            .build()
        FaceDetection.getClient(options)
    }

    DisposableEffect(Unit) {
        onDispose {
            cameraExecutor.shutdown()
            faceDetector.close()
        }
    }

    // ======================================================
    // ANIMATION
    // ======================================================

    var startAnimation by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (startAnimation) 1.2f else 1f,
        animationSpec = tween(600),
        label = "circleScale"
    )

    LaunchedEffect(Unit) {
        delay(800)
        startAnimation = true
        delay(1500)
        startAnimation = false
    }

    // ======================================================
    // UI
    // ======================================================

    BaseNoToolBarSmoothLayout(themeViewModel = themeViewModel) {

        PremiumProgressDialog(visible = isLoading)
        GlobalPopDialogHost()

        Box(Modifier.fillMaxSize()) {

            // 🔵 Circular Camera
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(260.dp)
                    .scale(scale)
                    .clip(CircleShape)
            ) {

                CameraPreview(
                    context = context,
                    faceDetector = faceDetector,
                    cameraExecutor = cameraExecutor,
                    onFaceDetected = { face ->

                        analyzeFaceFeatures(
                            face = face,
                            currentState = currentState,
                            onStateChange = { currentState = it },
                            onInstructionChange = { instructionText = it },
                            initialFaceSize = initialFaceSize,
                            onInitialSizeSet = { initialFaceSize = it },
                            isZoomAwayDetected = isZoomAwayDetected,
                            onZoomAwayDetected = { isZoomAwayDetected = it },
                            onCompleted = {
                                isLoading = true
                                instructionText = "Processing..."

                                coroutineScope.launch {
                                    delay(3000)
                                    isLoading = false
                                    themeViewModel.navigateForward(Constants.SCREEN_THEME)
                                }

                            }
                        )
                    },
                    onImageCaptured = {
                        //    isLoading = false
                        //   themeViewModel.navigateForward(Constants.SCREEN_THEME)
                    }
                )
            }

            // 🔥 Instruction Banner
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 80.dp)
                    .background(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
                        RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                Text(
                    text = instructionText,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            // 🔐 Footer
            Text(
                text = "Secure Face Verification",
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
        }
    }
}

// ==========================================================
// LIVENESS ANALYZER
// ==========================================================

private fun analyzeFaceFeatures(
    face: Face,
    currentState: LivenessState,
    onStateChange: (LivenessState) -> Unit,
    onInstructionChange: (String) -> Unit,
    initialFaceSize: Float?,
    onInitialSizeSet: (Float) -> Unit,
    isZoomAwayDetected: Boolean,
    onZoomAwayDetected: (Boolean) -> Unit,
    onCompleted: () -> Unit
) {

    val leftEyeOpen = face.leftEyeOpenProbability ?: 0f
    val rightEyeOpen = face.rightEyeOpenProbability ?: 0f
    val smileProbability = face.smilingProbability ?: 0f

    val faceSize =
        face.boundingBox.width().toFloat() *
                face.boundingBox.height().toFloat()

    when (currentState) {

        LivenessState.BLINK -> {
            if (leftEyeOpen < 0.4f && rightEyeOpen < 0.4f) {
                onStateChange(LivenessState.SMILE)
            } else {
                onInstructionChange("Please blink your eyes")
            }
        }

        LivenessState.SMILE -> {
            if (smileProbability > 0.7f) {
                onStateChange(LivenessState.ZOOM_AWAY)
            } else {
                onInstructionChange("Please smile")
            }
        }

        LivenessState.ZOOM_AWAY -> {

            if (initialFaceSize == null) {
                onInitialSizeSet(faceSize)
                return
            }

            val target = initialFaceSize * 0.7f
            val minSize = initialFaceSize * 0.6f
            val maxSize = initialFaceSize * 1.1f

            when {
                faceSize > maxSize -> {
                    onInstructionChange("Move back a bit from the camera")
                }

                faceSize < minSize -> {
                    onInstructionChange("Move closer to the camera")
                }

                faceSize < target -> {
                    onZoomAwayDetected(true)
                    onStateChange(LivenessState.ZOOM_FORWARD)
                    onInstructionChange("Now move closer to the camera")
                }

                else -> {
                    onInstructionChange("Move slightly away")
                }
            }
        }

        LivenessState.ZOOM_FORWARD -> {

            if (initialFaceSize == null) return

            val minSize = initialFaceSize * 0.85f
            val maxSize = initialFaceSize * 0.95f

            if (isZoomAwayDetected && faceSize in minSize..maxSize) {
                onStateChange(LivenessState.COMPLETED)
                onInstructionChange("Hold steadily...")
                onCompleted()
            } else {
                onInstructionChange("Adjust your distance slightly")
            }
        }

        LivenessState.COMPLETED -> {
            onInstructionChange("Processing...")
        }
    }
}