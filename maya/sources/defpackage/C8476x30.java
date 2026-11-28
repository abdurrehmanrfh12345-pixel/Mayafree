package defpackage;

import android.text.InputFilter;
import android.widget.TextView;

/* renamed from: x30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8476x30 extends HO2 {
    public final C8226w30 b;

    public C8476x30(TextView textView) {
        this.b = new C8226w30(textView);
    }

    @Override // defpackage.HO2
    public final InputFilter[] d(InputFilter[] inputFilterArr) {
        return C4976j30.c() ^ true ? inputFilterArr : this.b.d(inputFilterArr);
    }

    @Override // defpackage.HO2
    public final void j(boolean z) {
        if (!C4976j30.c()) {
            return;
        }
        this.b.j(z);
    }

    @Override // defpackage.HO2
    public final void k(boolean z) {
        boolean z2 = !C4976j30.c();
        C8226w30 c8226w30 = this.b;
        if (z2) {
            c8226w30.d = z;
        } else {
            c8226w30.k(z);
        }
    }
}
