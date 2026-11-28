package defpackage;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;

/* loaded from: classes.dex */
public final class LW0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaForegroundService P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LW0(MayaForegroundService mayaForegroundService, int i) {
        super(0);
        this.O = i;
        this.P = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object rk1;
        ActivityInfo activityInfo;
        switch (this.O) {
            case 0:
                this.P.i0 = 0;
                this.P.V3 = 0;
                return C0589Fq2.a;
            case 1:
                return new C0082Au(this.P.getApplicationContext());
            case 2:
                return new C0145Bj2(this.P.getApplicationContext());
            case 3:
                return new JB2(this.P.getApplicationContext(), this.P.J1);
            case 4:
                U41 u41 = this.P.O;
                return (u41 == null || !u41.I()) ? "live" : "agentic";
            case 5:
                return C5735m50.h.E(this.P.getApplicationContext());
            case 6:
                return new C50(this.P.getApplicationContext());
            case 7:
                if (this.P.p0) {
                    C0082Au Z1 = this.P.Z1();
                    Z1.f = KX2.d(Z1.d, null, 0, new C8687xu(Z1, new C6343oW0(this.P, 6), null), 3);
                } else {
                    this.P.P2();
                }
                return C0589Fq2.a;
            case 8:
                try {
                    ResolveInfo resolveActivity = this.P.getPackageManager().resolveActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 65536);
                    rk1 = (resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null) ? null : activityInfo.packageName;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                return (String) (rk1 instanceof RK1 ? null : rk1);
            case 9:
                return new C4887ih1(this.P.getApplicationContext());
            case 10:
                MayaForegroundService mayaForegroundService = this.P;
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C1929So f = AbstractC4088fV2.f(mayaForegroundService.getApplicationContext());
                File file = W5.a;
                YK1.d("POWER flip -> ", f.d());
                R72 r72 = mayaForegroundService.S1;
                if (r72 != null) {
                    C1825Ro c1825Ro = (C1825Ro) f.c;
                    r72.r = !c1825Ro.a || c1825Ro.d;
                }
                M92 m92 = mayaForegroundService.Z1;
                m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
                KX2.d(mayaForegroundService.N, null, 0, new C7592tW0(mayaForegroundService, f, null), 3);
                if (!f.c() && mayaForegroundService.d0 && mayaForegroundService.O == null) {
                    mayaForegroundService.X2("battery saver");
                }
                return C0589Fq2.a;
            case 11:
                long j = this.P.N0;
                long j2 = 0;
                if (this.P.O != null && j != 0) {
                    j2 = Math.min(SystemClock.elapsedRealtime() - j, System.currentTimeMillis() - this.P.M0);
                }
                return Long.valueOf(j2);
            case 12:
                this.P.J0 = System.currentTimeMillis();
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                MayaForegroundService mayaForegroundService2 = this.P;
                return new C0812Hu1(mayaForegroundService2.getApplicationContext(), new C6343oW0(mayaForegroundService2, 12));
            case TYPE_ENUM_VALUE:
                return new WD1(this.P.getApplicationContext());
            case 15:
                U41 u412 = this.P.O;
                if (u412 != null) {
                    byte[] bArr = XO.m;
                    InterfaceC3945ew2 interfaceC3945ew2 = u412.W;
                    (interfaceC3945ew2 != null ? interfaceC3945ew2 : null).a(bArr);
                }
                return C0589Fq2.a;
            case 16:
                MayaForegroundService mayaForegroundService3 = this.P;
                mayaForegroundService3.R4.a();
                mayaForegroundService3.Q4.post(new Q9(mayaForegroundService3, 26));
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                MayaForegroundService mayaForegroundService4 = this.P;
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                mayaForegroundService4.Z1().h();
                this.P.q0 = false;
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                return IW1.g.d(this.P.getApplicationContext()).e();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return IW1.g.d(this.P.getApplicationContext()).g();
            case 20:
                return IW1.g.d(this.P.getApplicationContext()).p();
            case 21:
                return this.P.R;
            case 22:
                return this.P.R;
            case 23:
                C6965r02 e = B02.g.i(this.P.getApplicationContext()).e("youtube-script");
                if (e == null) {
                    return null;
                }
                if (!e.f) {
                    e = null;
                }
                if (e != null) {
                    return e.c;
                }
                return null;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                return Boolean.valueOf(this.P.n2());
            case 25:
                return Boolean.valueOf(C4536hI0.w.r(this.P.getApplicationContext()).s());
            case 26:
                C3160bo0 c3160bo04 = MayaForegroundService.p5;
                this.P.Z2();
                return C0589Fq2.a;
            case 27:
                C3160bo0 c3160bo05 = MayaForegroundService.p5;
                this.P.b3();
                return C0589Fq2.a;
            case 28:
                return this.P.z3.a.J2;
            default:
                C3160bo0 c3160bo06 = MayaForegroundService.p5;
                this.P.h3();
                return C0589Fq2.a;
        }
    }
}
