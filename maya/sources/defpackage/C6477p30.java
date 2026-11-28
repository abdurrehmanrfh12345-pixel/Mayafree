package defpackage;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;

/* renamed from: p30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6477p30 extends InputConnectionWrapper {
    public final TextView a;
    public final C3841eW2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6477p30(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        C3841eW2 c3841eW2 = new C3841eW2(26);
        this.a = textView;
        this.b = c3841eW2;
        if (C4976j30.c()) {
            C4976j30.a().i(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return C3841eW2.x(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return C3841eW2.x(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
