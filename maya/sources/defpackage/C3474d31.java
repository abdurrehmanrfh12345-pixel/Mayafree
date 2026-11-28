package defpackage;

import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Arrays;

/* renamed from: d31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3474d31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ short[] T;
    public final /* synthetic */ String U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3474d31(short[] sArr, String str, MayaForegroundService mayaForegroundService, long j, CS cs) {
        super(2, cs);
        this.T = sArr;
        this.U = str;
        this.V = mayaForegroundService;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3474d31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3474d31 c3474d31 = new C3474d31(this.T, this.U, this.V, this.W, cs);
        c3474d31.S = obj;
        return c3474d31;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00dd, code lost:
    
        if ((defpackage.C2172Uw2.n(r10).equals("boss") ? r11.equals("boss") : true) == false) goto L53;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = this.T.length;
            float[] fArr = new float[length];
            boolean z = false;
            for (int i2 = 0; i2 < length; i2++) {
                fArr[i2] = this.T[i2] / 32768.0f;
            }
            try {
                rk1 = C2994b82.d.p(this.V.getApplicationContext()).b(fArr);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            float[] fArr2 = (float[]) rk1;
            if (fArr2 == null) {
                return c0589Fq2;
            }
            float length2 = fArr2.length / 16000.0f;
            if (length2 < 0.5f) {
                File file = W5.a;
                AbstractC8195vw.v("WAKE verify: speech=", String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length2)}, 1)), "s — too short, allowed");
                return c0589Fq2;
            }
            try {
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                rk12 = C2172Uw2.v(fArr2);
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            if (rk12 instanceof RK1) {
                rk12 = null;
            }
            C1860Rw2 c1860Rw2 = (C1860Rw2) rk12;
            if (c1860Rw2 == null) {
                return c0589Fq2;
            }
            String str = this.U;
            String str2 = c1860Rw2.b;
            int i3 = c1860Rw2.h;
            if (!str.equals("everyone") && length2 >= 0.5f) {
                int C = AbstractC8195vw.C(i3);
                if (C == 0 || C == 1) {
                    C2172Uw2 c2172Uw22 = C2172Uw2.a;
                } else {
                    if (C != 2) {
                        if (C != 3 && C != 4) {
                            throw new RuntimeException();
                        }
                    }
                    z = true;
                }
            }
            File file2 = W5.a;
            int i4 = c1860Rw2.h;
            String str3 = c1860Rw2.b;
            String format = String.format("%.2f", Arrays.copyOf(new Object[]{new Float(c1860Rw2.c)}, 1));
            String format2 = String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length2)}, 1));
            String str4 = this.U;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            String str5 = z ? "-> REJECTED" : "-> allowed";
            StringBuilder sb = new StringBuilder("WAKE verify: conf=");
            sb.append(AbstractC2628Zg2.z(i4));
            sb.append(" role=");
            sb.append(str3);
            sb.append(" score=");
            AbstractC3637di0.o(sb, format, " speech=", format2, "s mode=");
            sb.append(str4);
            sb.append(" ms=");
            sb.append(elapsedRealtime2);
            AbstractC8195vw.z(sb, " ", str5);
            if (z && this.V.g4 == this.W && !this.V.d0) {
                C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                C3223c31 c3223c31 = new C3223c31(this.W, null, this.V);
                this.R = 1;
                if (KX2.h(c2646Zl0, c3223c31, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
