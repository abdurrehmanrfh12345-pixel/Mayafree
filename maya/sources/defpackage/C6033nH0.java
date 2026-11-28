package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;

/* renamed from: nH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6033nH0 {
    public final InterfaceC0543Ff0 a;
    public final C7700tx0 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public C0669Gk2 j;
    public C2332Wk2 k;
    public InterfaceC8641xi1 l;
    public WF1 m;
    public WF1 n;
    public final Object c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = C4329gT0.a();
    public final Matrix q = new Matrix();

    public C6033nH0(C6362ob c6362ob, C7700tx0 c7700tx0) {
        this.a = c6362ob;
        this.b = c7700tx0;
    }

    public final void a() {
        C7700tx0 c7700tx0;
        EnumC6546pK1 enumC6546pK1;
        CursorAnchorInfo.Builder builder;
        C7700tx0 c7700tx02 = this.b;
        if (c7700tx02.D().isActive((View) c7700tx02.O)) {
            float[] fArr = this.p;
            C4329gT0.d(fArr);
            this.a.l(new C4329gT0(fArr));
            WF1 wf1 = this.n;
            C4329gT0.h(-wf1.a, -wf1.b, 0.0f, fArr);
            Matrix matrix = this.q;
            JS2.e(matrix, fArr);
            C0669Gk2 c0669Gk2 = this.j;
            InterfaceC8641xi1 interfaceC8641xi1 = this.l;
            C2332Wk2 c2332Wk2 = this.k;
            WF1 wf12 = this.m;
            WF1 wf13 = this.n;
            boolean z = this.f;
            boolean z2 = this.g;
            boolean z3 = this.h;
            boolean z4 = this.i;
            CursorAnchorInfo.Builder builder2 = this.o;
            builder2.reset();
            builder2.setMatrix(matrix);
            long j = c0669Gk2.b;
            int e = C4904il2.e(j);
            builder2.setSelectionRange(e, C4904il2.d(j));
            EnumC6546pK1 enumC6546pK12 = EnumC6546pK1.O;
            if (!z || e < 0) {
                c7700tx0 = c7700tx02;
                enumC6546pK1 = enumC6546pK12;
                builder = builder2;
            } else {
                int g = interfaceC8641xi1.g(e);
                WF1 c = c2332Wk2.c(g);
                float k = BU2.k(c.a, 0.0f, (int) (c2332Wk2.c >> 32));
                boolean e2 = AbstractC6107nZ2.e(wf12, k, c.b);
                boolean e3 = AbstractC6107nZ2.e(wf12, k, c.d);
                boolean z5 = c2332Wk2.a(g) == enumC6546pK12;
                int i = (e2 || e3) ? 1 : 0;
                if (!e2 || !e3) {
                    i |= 2;
                }
                int i2 = z5 ? i | 4 : i;
                float f = c.b;
                float f2 = c.d;
                enumC6546pK1 = enumC6546pK12;
                c7700tx0 = c7700tx02;
                builder = builder2;
                builder2.setInsertionMarkerLocation(k, f, f2, f2, i2);
            }
            if (z2) {
                C4904il2 c4904il2 = c0669Gk2.c;
                int e4 = c4904il2 != null ? C4904il2.e(c4904il2.a) : -1;
                int d = c4904il2 != null ? C4904il2.d(c4904il2.a) : -1;
                if (e4 >= 0 && e4 < d) {
                    builder.setComposingText(e4, c0669Gk2.a.N.subSequence(e4, d));
                    int g2 = interfaceC8641xi1.g(e4);
                    int g3 = interfaceC8641xi1.g(d);
                    float[] fArr2 = new float[(g3 - g2) * 4];
                    c2332Wk2.b.a(JO2.a(g2, g3), fArr2);
                    while (e4 < d) {
                        int g4 = interfaceC8641xi1.g(e4);
                        int i3 = (g4 - g2) * 4;
                        float f3 = fArr2[i3];
                        float f4 = fArr2[i3 + 1];
                        int i4 = g2;
                        float f5 = fArr2[i3 + 2];
                        float f6 = fArr2[i3 + 3];
                        int i5 = d;
                        int i6 = (wf12.c <= f3 || f5 <= wf12.a || wf12.d <= f4 || f6 <= wf12.b) ? 0 : 1;
                        if (!AbstractC6107nZ2.e(wf12, f3, f4) || !AbstractC6107nZ2.e(wf12, f5, f6)) {
                            i6 |= 2;
                        }
                        if (c2332Wk2.a(g4) == enumC6546pK1) {
                            i6 |= 4;
                        }
                        builder.addCharacterBounds(e4, f3, f4, f5, f6, i6);
                        e4++;
                        g2 = i4;
                        d = i5;
                    }
                }
            }
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 33 && z3) {
                AbstractC5334kU.a(builder, wf13);
            }
            if (i7 >= 34 && z4) {
                AbstractC5834mU.a(builder, c2332Wk2, wf12);
            }
            c7700tx0.D().updateCursorAnchorInfo((View) c7700tx0.O, builder.build());
            this.e = false;
        }
    }
}
