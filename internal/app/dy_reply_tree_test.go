package app

import (
	"slices"
	"testing"

	"douyin/internal/dy"
)

func TestOrderReplyTree(t *testing.T) {
	t.Parallel()
	items := []dy.Comment{
		{ID: "a", Author: "甲", Text: "第一层"},
		{ID: "b", Author: "乙", Text: "第二层", ReplyTo: "甲", ReplyToReplyID: "a"},
		{ID: "c", Author: "丙", Text: "第三层", ReplyTo: "乙", ReplyToReplyID: "b"},
		{ID: "d", Author: "丁", Text: "另一条第二层", ReplyTo: "甲", ReplyToReplyID: "a"},
		{ID: "e", Author: "戊", Text: "父回复未加载", ReplyTo: "某人", ReplyToReplyID: "missing"},
		{ID: "f", Author: "己", Text: "第三条第三层", ReplyTo: "乙", ReplyToReplyID: "b"},
	}
	want := []string{"a", "b", "c", "f", "d", "e"}
	wantDepth := []int{0, 1, 2, 2, 1, 0}
	got, depths := orderReplyTree(items)
	ids := make([]string, len(got))
	for i, cm := range got {
		ids[i] = cm.ID
	}
	if !slices.Equal(ids, want) || !slices.Equal(depths, wantDepth) {
		t.Fatalf("order = %v depths = %v, want %v %v", ids, depths, want, wantDepth)
	}
}

func TestOrderReplyTreeCycleAndSelfParent(t *testing.T) {
	t.Parallel()
	items := []dy.Comment{
		{ID: "x", ReplyToReplyID: "y"},
		{ID: "y", ReplyToReplyID: "x"},
		{ID: "z", ReplyToReplyID: "z"},
		{ID: "w"},
	}
	got, depths := orderReplyTree(items)
	if len(got) != len(items) {
		t.Fatalf("dropped replies: %d of %d", len(got), len(items))
	}
	for i, cm := range got {
		if cm.ID == "z" && depths[i] != 0 {
			t.Fatalf("self-parent reply z got depth %d, want 0", depths[i])
		}
		if depths[i] < 0 || depths[i] >= len(items) {
			t.Fatalf("reply %s got out-of-range depth %d", cm.ID, depths[i])
		}
	}
}

func TestOrderReplyTreeEmpty(t *testing.T) {
	t.Parallel()
	got, depths := orderReplyTree(nil)
	if len(got) != 0 || len(depths) != 0 {
		t.Fatalf("empty: %v %v", got, depths)
	}
}
