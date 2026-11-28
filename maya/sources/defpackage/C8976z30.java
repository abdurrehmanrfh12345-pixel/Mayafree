package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* renamed from: z30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8976z30 implements TextWatcher {
    public final EditText N;
    public C8726y30 P;
    public final boolean O = false;
    public boolean Q = true;

    public C8976z30(EditText editText) {
        this.N = editText;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C4976j30 a = C4976j30.a();
            if (editableText == null) {
                length = 0;
            } else {
                a.getClass();
                length = editableText.length();
            }
            a.g(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        EditText editText = this.N;
        if (editText.isInEditMode() || !this.Q) {
            return;
        }
        if ((this.O || C4976j30.c()) && i2 <= i3 && (charSequence instanceof Spannable)) {
            int b = C4976j30.a().b();
            if (b != 0) {
                if (b == 1) {
                    C4976j30.a().g(i, i3 + i, 0, (Spannable) charSequence);
                    return;
                } else if (b != 3) {
                    return;
                }
            }
            C4976j30 a = C4976j30.a();
            if (this.P == null) {
                this.P = new C8726y30(editText);
            }
            a.h(this.P);
        }
    }
}
