package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Ct1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0288Ct1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ J92 S;
    public final /* synthetic */ C1941Sr T;
    public final /* synthetic */ C8190vu2 U;
    public final /* synthetic */ C0264Cn1 V;
    public final /* synthetic */ RG W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ C6906qm Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ long[] b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0288Ct1(InterfaceC1367Nd1 interfaceC1367Nd1, C1941Sr c1941Sr, C8190vu2 c8190vu2, C0264Cn1 c0264Cn1, RG rg, GR0 gr0, Context context, C6906qm c6906qm, InterfaceC1367Nd1 interfaceC1367Nd12, long[] jArr, CS cs) {
        super(2, cs);
        this.S = interfaceC1367Nd1;
        this.T = c1941Sr;
        this.U = c8190vu2;
        this.V = c0264Cn1;
        this.W = rg;
        this.X = gr0;
        this.Y = context;
        this.Z = c6906qm;
        this.a0 = interfaceC1367Nd12;
        this.b0 = jArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0288Ct1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0288Ct1((InterfaceC1367Nd1) this.S, this.T, this.U, this.V, this.W, (GR0) this.X, this.Y, this.Z, this.a0, this.b0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b7 -> B:10:0x00ba). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c8 -> B:10:0x00ba). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C7655tm c7655tm;
        EnumC7155rm e;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        int i2 = 1;
        if (i == 0 || i == 1) {
            LX2.c(obj);
            while (!((Boolean) this.a0.getValue()).booleanValue()) {
                this.R = i2;
                if (AbstractC4040fJ2.d(40L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            C1817Rm c1817Rm = (C1817Rm) this.S.getValue();
            EnumC5732m41 enumC5732m41 = c1817Rm.c;
            EnumC5732m41 enumC5732m412 = EnumC5732m41.Q;
            float f = c1817Rm.a;
            float a = this.T.a(enumC5732m41 == enumC5732m412 ? f : 0.0f);
            float f2 = a >= 0.02f ? a : 0.0f;
            C8190vu2 c8190vu2 = this.U;
            c8190vu2.setVoiceLevel(f2);
            c7655tm = (C7655tm) MayaForegroundService.l6.N.getValue();
            RG rg = this.W;
            if (c7655tm != null) {
                long[] jArr = this.b0;
                long j = jArr[0];
                long j2 = c7655tm.a;
                if (j2 != j) {
                    jArr[0] = j2;
                    rg.a(c7655tm.b, c7655tm.c, c7655tm.d);
                }
            }
            e = rg.e(this.V.a(c1817Rm.c, f), c1817Rm.b, SystemClock.uptimeMillis());
            if (e == null) {
                this.X.a();
                return C0589Fq2.a;
            }
            ConcurrentHashMap concurrentHashMap = AbstractC0570Fm.a;
            File c = AbstractC0570Fm.c(this.Y, this.Z, e);
            if (c == null) {
                this.R = 2;
                if (AbstractC4040fJ2.d(40L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                c8190vu2.h(e, c);
                this.R = 3;
                if (AbstractC4040fJ2.d(40L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            i2 = 1;
            while (!((Boolean) this.a0.getValue()).booleanValue()) {
            }
            C1817Rm c1817Rm2 = (C1817Rm) this.S.getValue();
            EnumC5732m41 enumC5732m413 = c1817Rm2.c;
            EnumC5732m41 enumC5732m4122 = EnumC5732m41.Q;
            float f3 = c1817Rm2.a;
            float a2 = this.T.a(enumC5732m413 == enumC5732m4122 ? f3 : 0.0f);
            if (a2 >= 0.02f) {
            }
            C8190vu2 c8190vu22 = this.U;
            c8190vu22.setVoiceLevel(f2);
            c7655tm = (C7655tm) MayaForegroundService.l6.N.getValue();
            RG rg2 = this.W;
            if (c7655tm != null) {
            }
            e = rg2.e(this.V.a(c1817Rm2.c, f3), c1817Rm2.b, SystemClock.uptimeMillis());
            if (e == null) {
            }
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            i2 = 1;
            while (!((Boolean) this.a0.getValue()).booleanValue()) {
            }
            C1817Rm c1817Rm22 = (C1817Rm) this.S.getValue();
            EnumC5732m41 enumC5732m4132 = c1817Rm22.c;
            EnumC5732m41 enumC5732m41222 = EnumC5732m41.Q;
            float f32 = c1817Rm22.a;
            float a22 = this.T.a(enumC5732m4132 == enumC5732m41222 ? f32 : 0.0f);
            if (a22 >= 0.02f) {
            }
            C8190vu2 c8190vu222 = this.U;
            c8190vu222.setVoiceLevel(f2);
            c7655tm = (C7655tm) MayaForegroundService.l6.N.getValue();
            RG rg22 = this.W;
            if (c7655tm != null) {
            }
            e = rg22.e(this.V.a(c1817Rm22.c, f32), c1817Rm22.b, SystemClock.uptimeMillis());
            if (e == null) {
            }
        }
    }
}
