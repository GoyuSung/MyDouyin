package dev.margbug.mydouyin.tv.player

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class VideoOrientationTest {
    @Test
    fun quarterTurnsSwapDimensionsAndHalfTurnDoesNot() {
        assertTrue(VideoRotation.CLOCKWISE_90.swapsDimensions)
        assertTrue(VideoRotation.COUNTERCLOCKWISE_90.swapsDimensions)
        assertFalse(VideoRotation.NORMAL.swapsDimensions)
        assertFalse(VideoRotation.ROTATE_180.swapsDimensions)
        assertEquals(90f, VideoRotation.CLOCKWISE_90.degrees)
        assertEquals(270f, VideoRotation.COUNTERCLOCKWISE_90.degrees)
        assertEquals(180f, VideoRotation.ROTATE_180.degrees)
    }

    @Test
    fun mirrorFlipsOnlyTheChosenAxis() {
        assertEquals(1f, VideoMirror.NONE.scaleX)
        assertEquals(1f, VideoMirror.NONE.scaleY)
        assertEquals(-1f, VideoMirror.HORIZONTAL.scaleX)
        assertEquals(1f, VideoMirror.HORIZONTAL.scaleY)
        assertEquals(1f, VideoMirror.VERTICAL.scaleX)
        assertEquals(-1f, VideoMirror.VERTICAL.scaleY)
    }

    @Test
    fun orientedSizeSwapsOnlyForQuarterTurns() {
        val box = DpSize(160.dp, 90.dp)
        assertEquals(box, VideoOrientation().orientedSize(box))
        assertEquals(DpSize(90.dp, 160.dp), VideoOrientation(VideoRotation.CLOCKWISE_90).orientedSize(box))
        assertEquals(DpSize(90.dp, 160.dp), VideoOrientation(VideoRotation.COUNTERCLOCKWISE_90).orientedSize(box))
        assertEquals(box, VideoOrientation(VideoRotation.ROTATE_180).orientedSize(box))
    }

    @Test
    fun defaultOrientationIsIdentity() {
        val default = VideoOrientation()
        assertTrue(default.isDefault)
        assertFalse(VideoOrientation(rotation = VideoRotation.CLOCKWISE_90).isDefault)
        assertFalse(VideoOrientation(mirror = VideoMirror.HORIZONTAL).isDefault)
    }
}
