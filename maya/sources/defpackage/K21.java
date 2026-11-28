package defpackage;

import android.os.PowerManager;
import android.os.SystemClock;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Set;

/* loaded from: classes.dex */
public final class K21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K21(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((K21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new K21(this.T, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0129, code lost:
    
        r13 = r12.T;
        r0 = r13.g0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x012f, code lost:
    
        if (r13.d0 != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0135, code lost:
    
        if (r12.T.y0 == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0144, code lost:
    
        return defpackage.C0589Fq2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0137, code lost:
    
        if (r0 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0139, code lost:
    
        r13 = r12.T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x013d, code lost:
    
        if (r13.f0 != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x013f, code lost:
    
        r13.e3(r0);
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.S;
        if (i2 == 0) {
            LX2.c(obj);
            i = 0;
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.R;
            LX2.c(obj);
        }
        while (true) {
            if (!this.T.d0 && !this.T.y0) {
                break;
            }
            MayaForegroundService mayaForegroundService = this.T;
            if (mayaForegroundService.g0 != null) {
                break;
            }
            int i3 = i + 1;
            try {
                mayaForegroundService.g0 = C6711pz2.a.b(mayaForegroundService.getApplicationContext());
                MayaForegroundService mayaForegroundService2 = this.T;
                if (!mayaForegroundService2.l0) {
                    break;
                }
                mayaForegroundService2.l0 = false;
                mayaForegroundService2.z3(MayaForegroundService.u5);
                break;
            } catch (C8863yb1 unused) {
                MayaForegroundService mayaForegroundService3 = this.T;
                if (mayaForegroundService3.d0 && mayaForegroundService3.O == null) {
                    int i4 = mayaForegroundService3.j5;
                    try {
                        rk1 = Boolean.valueOf(((PowerManager) mayaForegroundService3.getSystemService("power")).isPowerSaveMode());
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    boolean booleanValue = ((Boolean) rk1).booleanValue();
                    Set set = AbstractC9210zz2.a;
                    C8363wb1 c8363wb1 = C8363wb1.a;
                    long j = C8363wb1.e;
                    long j2 = 0;
                    if ((C8363wb1.b == 1) && !C8363wb1.d && j != 0) {
                        j2 = SystemClock.elapsedRealtime() - j;
                    }
                    Integer num = null;
                    if (j2 >= 60000) {
                        if (AbstractC9210zz2.a.contains(Integer.valueOf(i4)) || i4 == R.string.system_status_wake_waits || i4 == R.string.system_status_wake_waits_saver) {
                            int i5 = booleanValue ? R.string.system_status_wake_waits_saver : R.string.system_status_wake_waits;
                            if (i4 != i5) {
                                num = Integer.valueOf(i5);
                            }
                        }
                    }
                    if (num != null) {
                        int intValue = num.intValue();
                        if (i4 != R.string.system_status_wake_waits && i4 != R.string.system_status_wake_waits_saver) {
                            if (mayaForegroundService3.m0 == null) {
                                File file = W5.a;
                                AbstractC8195vw.v("WAKE standby line now says the wake word waits for a core (saver=", booleanValue ? "on" : "off", ")");
                            }
                            mayaForegroundService3.m0 = Integer.valueOf(i4);
                        }
                        mayaForegroundService3.z3(intValue);
                    }
                }
                this.R = i;
                this.S = 1;
                if (AbstractC4040fJ2.d(3000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } catch (Throwable unused2) {
                MayaForegroundService mayaForegroundService4 = this.T;
                if (!mayaForegroundService4.l0) {
                    mayaForegroundService4.l0 = true;
                    mayaForegroundService4.z3(R.string.system_status_wake_loading);
                }
                long i6 = BU2.i(i3 * 2000, 30000L);
                this.R = i3;
                this.S = 2;
                if (AbstractC4040fJ2.d(i6, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                i = i3;
            }
        }
    }
}
