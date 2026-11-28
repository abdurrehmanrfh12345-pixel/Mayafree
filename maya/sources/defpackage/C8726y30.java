package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* renamed from: y30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8726y30 extends AbstractC4476h30 {
    public final WeakReference a;

    public C8726y30(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // defpackage.AbstractC4476h30
    public final void b() {
        C8976z30.a((EditText) this.a.get(), 1);
    }
}
