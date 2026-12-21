package com.ace.aurora

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke

@Composable
fun LockIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawArc(color = color, startAngle = 180f, sweepAngle = 180f, useCenter = false, topLeft = Offset(w * 0.28f, h * 0.10f), size = Size(w * 0.44f, h * 0.52f), style = Stroke(width = w * 0.12f, cap = StrokeCap.Round))
        drawRoundRect(color = color, topLeft = Offset(w * 0.18f, h * 0.42f), size = Size(w * 0.64f, h * 0.46f), cornerRadius = CornerRadius(w * 0.12f, w * 0.12f))
    }
}

@Composable
fun BackIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val p = Path()
        p.moveTo(w * 0.62f, h * 0.18f)
        p.lineTo(w * 0.32f, h * 0.50f)
        p.lineTo(w * 0.62f, h * 0.82f)
        drawPath(p, color, style = Stroke(width = w * 0.12f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun ForwardIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val p = Path()
        p.moveTo(w * 0.38f, h * 0.18f)
        p.lineTo(w * 0.68f, h * 0.50f)
        p.lineTo(w * 0.38f, h * 0.82f)
        drawPath(p, color, style = Stroke(width = w * 0.12f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun HomeIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val roof = Path()
        roof.moveTo(w * 0.14f, h * 0.50f)
        roof.lineTo(w * 0.50f, h * 0.18f)
        roof.lineTo(w * 0.86f, h * 0.50f)
        drawPath(roof, color, style = Stroke(width = w * 0.11f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        val body = Path()
        body.moveTo(w * 0.24f, h * 0.48f)
        body.lineTo(w * 0.24f, h * 0.84f)
        body.lineTo(w * 0.76f, h * 0.84f)
        body.lineTo(w * 0.76f, h * 0.48f)
        drawPath(body, color, style = Stroke(width = w * 0.11f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun TabsIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawRoundRect(color = color.copy(alpha = 0.55f), topLeft = Offset(w * 0.28f, h * 0.12f), size = Size(w * 0.56f, h * 0.56f), cornerRadius = CornerRadius(w * 0.14f, w * 0.14f), style = Stroke(width = w * 0.10f))
        drawRoundRect(color = color, topLeft = Offset(w * 0.12f, h * 0.30f), size = Size(w * 0.56f, h * 0.56f), cornerRadius = CornerRadius(w * 0.14f, w * 0.14f))
    }
}

@Composable
fun DownloadIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.11f
        drawLine(color, Offset(w * 0.50f, h * 0.14f), Offset(w * 0.50f, h * 0.62f), strokeWidth = sw, cap = StrokeCap.Round)
        val head = Path()
        head.moveTo(w * 0.28f, h * 0.42f)
        head.lineTo(w * 0.50f, h * 0.64f)
        head.lineTo(w * 0.72f, h * 0.42f)
        drawPath(head, color, style = Stroke(sw, cap = StrokeCap.Round, join = StrokeJoin.Round))
        val tray = Path()
        tray.moveTo(w * 0.14f, h * 0.72f)
        tray.lineTo(w * 0.14f, h * 0.86f)
        tray.lineTo(w * 0.86f, h * 0.86f)
        tray.lineTo(w * 0.86f, h * 0.72f)
        drawPath(tray, color, style = Stroke(sw, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun MoreIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color, radius = w * 0.09f, center = Offset(w * 0.22f, h * 0.5f))
        drawCircle(color, radius = w * 0.09f, center = Offset(w * 0.50f, h * 0.5f))
        drawCircle(color, radius = w * 0.09f, center = Offset(w * 0.78f, h * 0.5f))
    }
}

@Composable
fun PlayIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val p = Path()
        p.moveTo(w * 0.28f, h * 0.16f)
        p.lineTo(w * 0.84f, h * 0.50f)
        p.lineTo(w * 0.28f, h * 0.84f)
        p.close()
        drawPath(p, color)
    }
}

@Composable
fun SparkIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val p = Path()
        p.moveTo(w * 0.50f, h * 0.04f)
        p.quadraticTo(w * 0.56f, h * 0.44f, w * 0.96f, h * 0.50f)
        p.quadraticTo(w * 0.56f, h * 0.56f, w * 0.50f, h * 0.96f)
        p.quadraticTo(w * 0.44f, h * 0.56f, w * 0.04f, h * 0.50f)
        p.quadraticTo(w * 0.44f, h * 0.44f, w * 0.50f, h * 0.04f)
        p.close()
        drawPath(p, color)
    }
}

@Composable
fun ShieldIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val p = Path()
        p.moveTo(w * 0.50f, h * 0.08f)
        p.lineTo(w * 0.84f, h * 0.22f)
        p.lineTo(w * 0.84f, h * 0.52f)
        p.cubicTo(w * 0.84f, h * 0.72f, w * 0.68f, h * 0.86f, w * 0.50f, h * 0.94f)
        p.cubicTo(w * 0.32f, h * 0.86f, w * 0.16f, h * 0.72f, w * 0.16f, h * 0.52f)
        p.lineTo(w * 0.16f, h * 0.22f)
        p.close()
        drawPath(p, color, style = Stroke(width = w * 0.10f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun GlobeIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color, radius = w * 0.40f, center = Offset(w * 0.50f, h * 0.50f), style = Stroke(w * 0.10f))
        drawOval(color, topLeft = Offset(w * 0.31f, h * 0.10f), size = Size(w * 0.38f, h * 0.80f), style = Stroke(w * 0.08f))
        drawLine(color, Offset(w * 0.10f, h * 0.50f), Offset(w * 0.90f, h * 0.50f), strokeWidth = w * 0.08f)
    }
}

@Composable
fun IncognitoIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.09f
        drawLine(color, Offset(w * 0.08f, h * 0.58f), Offset(w * 0.92f, h * 0.58f), strokeWidth = sw * 1.5f, cap = StrokeCap.Round)
        drawArc(color = color, startAngle = 180f, sweepAngle = 180f, useCenter = false, topLeft = Offset(w * 0.28f, h * 0.20f), size = Size(w * 0.44f, h * 0.76f), style = Stroke(sw, cap = StrokeCap.Round))
        drawCircle(color, w * 0.15f, Offset(w * 0.28f, h * 0.80f), style = Stroke(sw))
        drawCircle(color, w * 0.15f, Offset(w * 0.72f, h * 0.80f), style = Stroke(sw))
    }
}

@Composable
fun BookmarkIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val p = Path()
        p.moveTo(w * 0.24f, h * 0.10f)
        p.lineTo(w * 0.76f, h * 0.10f)
        p.lineTo(w * 0.76f, h * 0.90f)
        p.lineTo(w * 0.50f, h * 0.68f)
        p.lineTo(w * 0.24f, h * 0.90f)
        p.close()
        drawPath(p, color, style = Stroke(w * 0.10f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun HistoryIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color, w * 0.38f, Offset(w * 0.50f, h * 0.50f), style = Stroke(w * 0.10f))
        drawLine(color, Offset(w * 0.50f, h * 0.50f), Offset(w * 0.50f, h * 0.28f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.50f, h * 0.50f), Offset(w * 0.66f, h * 0.60f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
    }
}

@Composable
fun ReaderIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.09f
        drawLine(color, Offset(w * 0.18f, h * 0.26f), Offset(w * 0.82f, h * 0.26f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.18f, h * 0.50f), Offset(w * 0.82f, h * 0.50f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.18f, h * 0.74f), Offset(w * 0.60f, h * 0.74f), strokeWidth = sw, cap = StrokeCap.Round)
    }
}

@Composable
fun PdfIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val p = Path()
        p.moveTo(w * 0.22f, h * 0.10f)
        p.lineTo(w * 0.60f, h * 0.10f)
        p.lineTo(w * 0.80f, h * 0.30f)
        p.lineTo(w * 0.80f, h * 0.90f)
        p.lineTo(w * 0.22f, h * 0.90f)
        p.close()
        drawPath(p, color, style = Stroke(w * 0.09f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        drawLine(color, Offset(w * 0.35f, h * 0.56f), Offset(w * 0.67f, h * 0.56f), strokeWidth = w * 0.08f, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.35f, h * 0.72f), Offset(w * 0.58f, h * 0.72f), strokeWidth = w * 0.08f, cap = StrokeCap.Round)
    }
}

@Composable
fun FindIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color, w * 0.28f, Offset(w * 0.42f, h * 0.42f), style = Stroke(w * 0.11f))
        drawLine(color, Offset(w * 0.62f, h * 0.62f), Offset(w * 0.86f, h * 0.86f), strokeWidth = w * 0.13f, cap = StrokeCap.Round)
    }
}

@Composable
fun DesktopIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawRoundRect(color, topLeft = Offset(w * 0.10f, h * 0.16f), size = Size(w * 0.80f, h * 0.52f), cornerRadius = CornerRadius(w * 0.08f, w * 0.08f), style = Stroke(w * 0.09f))
        drawLine(color, Offset(w * 0.50f, h * 0.68f), Offset(w * 0.50f, h * 0.84f), strokeWidth = w * 0.09f)
        drawLine(color, Offset(w * 0.30f, h * 0.86f), Offset(w * 0.70f, h * 0.86f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
    }
}

@Composable
fun MoonIcon(color: Color, cut: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color, w * 0.38f, Offset(w * 0.48f, h * 0.50f))
        drawCircle(cut, w * 0.32f, Offset(w * 0.64f, h * 0.40f))
    }
}

@Composable
fun ShotIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.10f
        drawLine(color, Offset(w * 0.12f, h * 0.30f), Offset(w * 0.12f, h * 0.12f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.12f, h * 0.12f), Offset(w * 0.30f, h * 0.12f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.88f, h * 0.30f), Offset(w * 0.88f, h * 0.12f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.88f, h * 0.12f), Offset(w * 0.70f, h * 0.12f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.12f, h * 0.70f), Offset(w * 0.12f, h * 0.88f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.12f, h * 0.88f), Offset(w * 0.30f, h * 0.88f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.88f, h * 0.70f), Offset(w * 0.88f, h * 0.88f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.88f, h * 0.88f), Offset(w * 0.70f, h * 0.88f), strokeWidth = sw, cap = StrokeCap.Round)
    }
}

@Composable
fun ShareIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color, w * 0.11f, Offset(w * 0.24f, h * 0.50f))
        drawCircle(color, w * 0.11f, Offset(w * 0.76f, h * 0.22f))
        drawCircle(color, w * 0.11f, Offset(w * 0.76f, h * 0.78f))
        drawLine(color, Offset(w * 0.24f, h * 0.50f), Offset(w * 0.76f, h * 0.22f), strokeWidth = w * 0.08f)
        drawLine(color, Offset(w * 0.24f, h * 0.50f), Offset(w * 0.76f, h * 0.78f), strokeWidth = w * 0.08f)
    }
}

@Composable
fun YouTubeGlyph(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawRoundRect(color, topLeft = Offset(w * 0.08f, h * 0.20f), size = Size(w * 0.84f, h * 0.60f), cornerRadius = CornerRadius(w * 0.18f, w * 0.18f), style = Stroke(w * 0.09f))
        val p = Path()
        p.moveTo(w * 0.42f, h * 0.38f)
        p.lineTo(w * 0.66f, h * 0.50f)
        p.lineTo(w * 0.42f, h * 0.62f)
        p.close()
        drawPath(p, color)
    }
}

@Composable
fun ScribdGlyph(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawRoundRect(color, topLeft = Offset(w * 0.24f, h * 0.10f), size = Size(w * 0.52f, h * 0.80f), cornerRadius = CornerRadius(w * 0.08f, w * 0.08f), style = Stroke(w * 0.09f))
        drawLine(color, Offset(w * 0.37f, h * 0.36f), Offset(w * 0.63f, h * 0.36f), strokeWidth = w * 0.08f, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.37f, h * 0.52f), Offset(w * 0.63f, h * 0.52f), strokeWidth = w * 0.08f, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.37f, h * 0.68f), Offset(w * 0.56f, h * 0.68f), strokeWidth = w * 0.08f, cap = StrokeCap.Round)
    }
}

@Composable
fun BookGlyph(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val p = Path()
        p.moveTo(w * 0.50f, h * 0.26f)
        p.cubicTo(w * 0.36f, h * 0.12f, w * 0.20f, h * 0.14f, w * 0.12f, h * 0.22f)
        p.lineTo(w * 0.12f, h * 0.78f)
        p.cubicTo(w * 0.20f, h * 0.70f, w * 0.36f, h * 0.68f, w * 0.50f, h * 0.80f)
        p.cubicTo(w * 0.64f, h * 0.68f, w * 0.80f, h * 0.70f, w * 0.88f, h * 0.78f)
        p.lineTo(w * 0.88f, h * 0.22f)
        p.cubicTo(w * 0.80f, h * 0.14f, w * 0.64f, h * 0.12f, w * 0.50f, h * 0.26f)
        p.close()
        drawPath(p, color, style = Stroke(w * 0.08f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        drawLine(color, Offset(w * 0.50f, h * 0.26f), Offset(w * 0.50f, h * 0.80f), strokeWidth = w * 0.08f)
    }
}

@Composable
fun DetectIcon(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color, w * 0.32f, Offset(w * 0.44f, h * 0.44f), style = Stroke(w * 0.09f))
        drawLine(color, Offset(w * 0.68f, h * 0.68f), Offset(w * 0.88f, h * 0.88f), strokeWidth = w * 0.11f, cap = StrokeCap.Round)
        val p = Path()
        p.moveTo(w * 0.37f, h * 0.30f)
        p.lineTo(w * 0.58f, h * 0.44f)
        p.lineTo(w * 0.37f, h * 0.58f)
        p.close()
        drawPath(p, color)
    }
}

@Composable
fun CrescentGlyph(color: Color, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawArc(color = color, startAngle = 70f, sweepAngle = 220f, useCenter = false, topLeft = Offset(w * 0.16f, h * 0.16f), size = Size(w * 0.68f, h * 0.68f), style = Stroke(w * 0.13f, cap = StrokeCap.Round))
        drawCircle(color, w * 0.07f, Offset(w * 0.68f, h * 0.34f))
    }
}
