package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* renamed from: if, reason: invalid class name */
/* loaded from: classes.dex */
public final class Cif extends HX2 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ WeakReference d;
    public final /* synthetic */ C6378of e;

    public Cif(C6378of c6378of, int i, int i2, WeakReference weakReference) {
        this.e = c6378of;
        this.b = i;
        this.c = i2;
        this.d = weakReference;
    }

    @Override // defpackage.HX2
    public final void b(int i) {
    }

    @Override // defpackage.HX2
    public final void c(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.b) != -1) {
            typeface = AbstractC6128nf.a(typeface, i, (this.c & 2) != 0);
        }
        C6378of c6378of = this.e;
        if (c6378of.m) {
            c6378of.l = typeface;
            TextView textView = (TextView) this.d.get();
            if (textView != null) {
                Field field = AbstractC3941ev2.a;
                if (textView.isAttachedToWindow()) {
                    textView.post(new RunnableC5127jf(textView, typeface, c6378of.j, 0));
                } else {
                    textView.setTypeface(typeface, c6378of.j);
                }
            }
        }
    }
}
