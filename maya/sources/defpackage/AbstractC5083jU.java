package defpackage;

import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;

/* renamed from: jU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5083jU {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, WF1 wf1) {
        EditorBoundsInfo.Builder editorBounds;
        EditorBoundsInfo.Builder handwritingBounds;
        EditorBoundsInfo build;
        CursorAnchorInfo.Builder editorBoundsInfo;
        editorBounds = U0.o().setEditorBounds(VU2.g(wf1));
        handwritingBounds = editorBounds.setHandwritingBounds(VU2.g(wf1));
        build = handwritingBounds.build();
        editorBoundsInfo = builder.setEditorBoundsInfo(build);
        return editorBoundsInfo;
    }
}
