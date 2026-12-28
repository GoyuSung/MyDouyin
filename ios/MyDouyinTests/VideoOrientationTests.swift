import XCTest
@testable import MyDouyin

final class VideoOrientationTests: XCTestCase {
    func testQuarterTurnsSwapDimensions() {
        XCTAssertTrue(VideoRotation.clockwise90.swapsDimensions)
        XCTAssertTrue(VideoRotation.counterclockwise90.swapsDimensions)
        XCTAssertFalse(VideoRotation.normal.swapsDimensions)
        XCTAssertFalse(VideoRotation.rotate180.swapsDimensions)
        XCTAssertEqual(VideoRotation.clockwise90.radians, .pi / 2)
        XCTAssertEqual(VideoRotation.counterclockwise90.radians, -.pi / 2)
        XCTAssertEqual(VideoRotation.rotate180.radians, .pi)
    }

    func testMirrorFlipsOnlyTheChosenAxis() {
        XCTAssertEqual(VideoMirror.none.scaleX, 1)
        XCTAssertEqual(VideoMirror.none.scaleY, 1)
        XCTAssertEqual(VideoMirror.horizontal.scaleX, -1)
        XCTAssertEqual(VideoMirror.horizontal.scaleY, 1)
        XCTAssertEqual(VideoMirror.vertical.scaleX, 1)
        XCTAssertEqual(VideoMirror.vertical.scaleY, -1)
    }

    func testMenuTitleMarksActiveOrientation() {
        XCTAssertEqual(VideoOrientation.default.menuTitle, "画面方向")
        XCTAssertEqual(VideoOrientation(rotation: .clockwise90).menuTitle, "画面方向 · 顺时针旋转 90°")
        XCTAssertEqual(VideoOrientation(mirror: .horizontal).menuTitle, "画面方向 · 水平镜像")
    }
}
