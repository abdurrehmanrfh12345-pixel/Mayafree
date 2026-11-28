package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.List;

/* renamed from: xk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8648xk0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ int S = 5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8648xk0(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8648xk0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8648xk0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C2743a82 c2743a82;
        LX2.c(obj);
        H72 h72 = I72.g;
        Context context = this.R;
        I72 g = h72.g(context);
        if (g == null) {
            return new C6899qk0(null, 0.0f, "Speaker model nahi mila.", null);
        }
        List list = AbstractC8898yk0.a;
        float[] a = AbstractC8898yk0.a(context, this.S);
        if (a == null) {
            return new C6899qk0(null, 0.0f, "Mic nahi mila — dobara try karo.", null);
        }
        float f = 0.0f;
        for (float f2 : a) {
            float abs = Math.abs(f2);
            if (abs > f) {
                f = abs;
            }
        }
        if (f > 0.99f) {
            return new C6899qk0(null, 0.0f, "Awaaz bahut tez thi (clipping) — thoda door se bolo.", null);
        }
        C3180bt0 c3180bt0 = C2994b82.d;
        C1727Qp1 d = c3180bt0.p(context).d(a);
        if (d == null) {
            c2743a82 = new C2743a82(0.0f, 0.0f, false);
        } else {
            boolean[] zArr = (boolean[]) d.N;
            boolean booleanValue = ((Boolean) d.O).booleanValue();
            int i = 0;
            for (boolean z : zArr) {
                if (z) {
                    i++;
                }
            }
            c2743a82 = new C2743a82((i * 512) / 16000.0f, i / zArr.length, booleanValue);
        }
        float f3 = c2743a82.a;
        if (f3 < 1.8f) {
            return new C6899qk0(null, f3, AbstractC1815Rl1.g("Sirf ", String.format("%.1f", Arrays.copyOf(new Object[]{new Float(f3)}, 1)), "s bol paaye — poora vaakya bolo."), null);
        }
        float[] b = c3180bt0.p(context).b(a);
        if (b.length != 0) {
            a = b;
        }
        float[] e = g.e(a);
        return e == null ? new C6899qk0(null, f3, "Voiceprint nahi ban paayi.", null) : new C6899qk0(e, f3, null, a);
    }
}
