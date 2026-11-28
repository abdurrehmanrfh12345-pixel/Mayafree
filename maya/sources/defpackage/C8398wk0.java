package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* renamed from: wk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8398wk0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ int T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8398wk0(int i, CS cs, Context context, String str) {
        super(2, cs);
        this.S = context;
        this.T = i;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8398wk0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8398wk0 c8398wk0 = new C8398wk0(this.T, cs, this.S, this.U);
        c8398wk0.R = obj;
        return c8398wk0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        RK1 rk1;
        Object rk12;
        LX2.c(obj);
        H72 h72 = I72.g;
        Context context = this.S;
        if (h72.g(context) == null) {
            return new C8148vk0(null, 0.0f, "Speaker model abhi phone pe nahi hai — Settings → Voice Guardian se download karo.", null);
        }
        C2172Uw2 c2172Uw2 = C2172Uw2.a;
        if (C2172Uw2.A().isEmpty()) {
            return new C8148vk0(null, 0.0f, "Pehle apni awaaz record karo.", null);
        }
        List list = AbstractC8898yk0.a;
        float[] a = AbstractC8898yk0.a(context, this.T);
        if (a == null) {
            return new C8148vk0(null, 0.0f, "Mic nahi mila — Talk band karke dobara try karo.", null);
        }
        float[] b = C2994b82.d.p(context).b(a);
        float length = b.length / 16000.0f;
        if (length < 1.0f) {
            return new C8148vk0(null, length, AbstractC1815Rl1.g("Sirf ", String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length)}, 1)), "s awaaz mili — poora vaakya bolo."), null);
        }
        C1860Rw2 v = C2172Uw2.v(b);
        try {
            int i = AbstractC4852iY1.a;
            rk1 = null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        if (rk1 != null) {
            throw new ClassCastException();
        }
        try {
            H72 h722 = I72.g;
            rk12 = H72.j(context).a();
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = "";
        }
        float f = v.c;
        new Float(f);
        File file = W5.a;
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length)}, 1));
        String format2 = String.format("%.3f", Arrays.copyOf(new Object[]{new Float(f)}, 1));
        StringBuilder sb = new StringBuilder("GUARD selftest label=");
        AbstractC3637di0.o(sb, this.U, " voiced=", format, "s active=");
        AbstractC3637di0.o(sb, (String) rk12, " score=", format2, " conf=");
        sb.append(AbstractC2628Zg2.z(v.h));
        sb.append(" shadow=- shadow_score=- shadow_raw=-");
        W5.c(sb.toString());
        return new C8148vk0(v, length, null, null);
    }
}
