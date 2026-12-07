
package com.mishraji.rescueher

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import java.io.File
import java.util.concurrent.Executor

class CameraActivity : ComponentActivity() {

        override fun onCreate(savedInstanceState: Bundle?) {
                    super.onCreate(savedInstanceState)

                            setContent {
                                            CameraScreen(
                                                                onClose = { finish() }
                                            )
                            }
        }
}

@Composable
private fun CameraScreen(
        onClose: () -> Unit
) {
        val context = LocalContext.current

            var consent by remember {
                        mutableStateOf(false)
            }

                var permissionGranted by remember {
                            mutableStateOf(
                                            ContextCompat.checkSelfPermission(
                                                                context,
                                                                                Manifest.permission.CAMERA
                                            ) == PackageManager.PERMISSION_GRANTED
                            )
                }

                    val permissionLauncher =
                            rememberLauncherForActivityResult(
                                            ActivityResultContracts.RequestPermission()
                            ) { granted ->
                                        permissionGranted = granted
                            }

                                MaterialTheme(
                                            colorScheme = darkColorScheme()
                                ) {
                                            Column(
                                                            modifier = Modifier
                                                                            .fillMaxSize()
                                                                                            .padding(20.dp)
                                            ) {

                                                            Text(
                                                                                text = "OPTIONAL CAMERA",
                                                                                                style = MaterialTheme.typography.headlineSmall
                                                            )

                                                                        Spacer(Modifier.height(12.dp))

                                                                                    Text(
                                                                                                        "Camera access is optional. " +
                                                                                                                        "Continue only if you understand and consent. " +
                                                                                                                                        "Captured photos remain in app-private storage."
                                                                                    )

                                                                                                Spacer(Modifier.height(18.dp))

                                                                                                            Row(
                                                                                                                                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                                                                                                            ) {
                                                                                                                                Checkbox(
                                                                                                                                                        checked = consent,
                                                                                                                                                                            onCheckedChange = {
                                                                                                                                                                                                        consent = it
                                                                                                                                                                            }
                                                                                                                                )

                                                                                                                                                Text("I understand and consent to camera use.")
                                                                                                            }

                                                                                                                        Spacer(Modifier.height(16.dp))

                                                                                                                                    if (!permissionGranted) {

                                                                                                                                                        Button(
                                                                                                                                                                                onClick = {
                                                                                                                                                                                                            permissionLauncher.launch(
                                                                                                                                                                                                                                            Manifest.permission.CAMERA
                                                                                                                                                                                                            )
                                                                                                                                                                                },
                                                                                                                                                                                                    enabled = consent,
                                                                                                                                                                                                                        modifier = Modifier.fillMaxWidth()
                                                                                                                                                        ) {
                                                                                                                                                                                Text("ALLOW CAMERA")
                                                                                                                                                        }

                                                                                                                                    } else if (consent) {

                                                                                                                                                        CameraPreview()
                                                                                                                                    }

                                                                                                                                                Spacer(Modifier.weight(1f))

                                                                                                                                                            OutlinedButton(
                                                                                                                                                                                onClick = onClose,
                                                                                                                                                                                                modifier = Modifier.fillMaxWidth()
                                                                                                                                                            ) {
                                                                                                                                                                                Text("CLOSE")
                                                                                                                                                            }
                                            }
                                }
}

@Composable
private fun CameraPreview() {

        val context = LocalContext.current
            val lifecycleOwner = LocalLifecycleOwner.current

                var imageCapture by remember {
                            mutableStateOf<ImageCapture?>(null)
                }

                    var cameraReady by remember {
                                mutableStateOf(false)
                    }

                        val executor: Executor =
                                remember { ContextCompat.getMainExecutor(context) }

                                    AndroidView(
                                                modifier = Modifier
                                                            .fillMaxWidth()
                                                                        .height(360.dp),

                                                                                factory = { ctx ->

                                                                                            val previewView = PreviewView(ctx)

                                                                                                        val cameraProviderFuture =
                                                                                                                        ProcessCameraProvider.getInstance(ctx)

                                                                                                                                    cameraProviderFuture.addListener({

                                                                                                                                                        try {
                                                                                                                                                                                val cameraProvider =
                                                                                                                                                                                                        cameraProviderFuture.get()

                                                                                                                                                                                                                            val preview = Preview.Builder()
                                                                                                                                                                                                                                                    .build()
                                                                                                                                                                                                                                                                            .also {
                                                                                                                                                                                                                                                                                                            it.surfaceProvider =
                                                                                                                                                                                                                                                                                                                                            previewView.surfaceProvider
                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                val capture = ImageCapture.Builder()
                                                                                                                                                                                                                                                                                                                        .build()

                                                                                                                                                                                                                                                                                                                                            imageCapture = capture

                                                                                                                                                                                                                                                                                                                                                                cameraProvider.unbindAll()

                                                                                                                                                                                                                                                                                                                                                                                    cameraProvider.bindToLifecycle(
                                                                                                                                                                                                                                                                                                                                                                                                                lifecycleOwner,
                                                                                                                                                                                                                                                                                                                                                                                                                                        CameraSelector.DEFAULT_FRONT_CAMERA,
                                                                                                                                                                                                                                                                                                                                                                                                                                                                preview,
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        capture
                                                                                                                                                                                                                                                                                                                                                                                    )

                                                                                                                                                                                                                                                                                                                                                                                                        cameraReady = true

                                                                                                                                                        } catch (_: Exception) {
                                                                                                                                                                                Toast.makeText(
                                                                                                                                                                                                            context,
                                                                                                                                                                                                                                    "Front camera unavailable.",
                                                                                                                                                                                                                                                            Toast.LENGTH_SHORT
                                                                                                                                                                                ).show()
                                                                                                                                                        }

                                                                                                                                    }, executor)

                                                                                                                                                previewView
                                                                                }
                                    )

                                        Spacer(Modifier.height(14.dp))

                                            Button(
                                                        onClick = {

                                                                        val capture = imageCapture ?: return@Button

                                                                                    val photoFile = File(
                                                                                                        context.filesDir,
                                                                                                                        "RESCUE_HER_${System.currentTimeMillis()}.jpg"
                                                                                    )

                                                                                                val outputOptions =
                                                                                                                ImageCapture.OutputFileOptions.Builder(
                                                                                                                                        photoFile
                                                                                                                ).build()

                                                                                                                            capture.takePicture(
                                                                                                                                                outputOptions,
                                                                                                                                                                executor,
                                                                                                                                                                                object : ImageCapture.OnImageSavedCallback {

                                                                                                                                                                                                        override fun onImageSaved(
                                                                                                                                                                                                                                    outputFileResults:
                                                                                                                                                                                                                                                                ImageCapture.OutputFileResults
                                                                                                                                                                                                        ) {
                                                                                                                                                                                                                                    Toast.makeText(
                                                                                                                                                                                                                                                                    context,
                                                                                                                                                                                                                                                                                                "Photo saved privately on this device.",
                                                                                                                                                                                                                                                                                                                            Toast.LENGTH_LONG
                                                                                                                                                                                                                                    ).show()
                                                                                                                                                                                                        }

                                                                                                                                                                                                                            override fun onError(
                                                                                                                                                                                                                                                        exception: ImageCaptureException
                                                                                                                                                                                                                            ) {
                                                                                                                                                                                                                                                        Toast.makeText(
                                                                                                                                                                                                                                                                                        context,
                                                                                                                                                                                                                                                                                                                    "Photo capture failed.",
                                                                                                                                                                                                                                                                                                                                                Toast.LENGTH_SHORT
                                                                                                                                                                                                                                                        ).show()
                                                                                                                                                                                                                            }
                                                                                                                                                                                }
                                                                                                                            )
                                                        },
                                                                enabled = cameraReady,
                                                                        modifier = Modifier.fillMaxWidth()
                                            ) {
                                                        Text("CAPTURE PHOTO")
                                            }
}

                                                                                                                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                            }
                                                                                                            }
                                            )
                                            )
                            }
        }
}