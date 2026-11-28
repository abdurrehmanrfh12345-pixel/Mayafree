package defpackage;

import android.media.AudioRecord;
import android.os.SystemClock;
import java.io.File;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class O82 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ ML R;
    public final /* synthetic */ AudioRecord S;
    public final /* synthetic */ byte[] T;
    public final /* synthetic */ S82 U;
    public final /* synthetic */ XB V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O82(NL nl, AudioRecord audioRecord, byte[] bArr, S82 s82, XB xb, long j, CS cs) {
        super(2, cs);
        this.R = nl;
        this.S = audioRecord;
        this.T = bArr;
        this.U = s82;
        this.V = xb;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        O82 o82 = (O82) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        o82.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new O82((NL) this.R, this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        while (!((C5004jA0) this.R).d0() && AbstractC3599dY2.g(this.O)) {
            AudioRecord audioRecord = this.S;
            byte[] bArr = this.T;
            int read = audioRecord.read(bArr, 0, bArr.length);
            if (read <= 0) {
                break;
            }
            byte[] copyOf = Arrays.copyOf(this.T, read);
            InterfaceC8166vo2 interfaceC8166vo2 = this.U.b;
            if (interfaceC8166vo2 == null || !interfaceC8166vo2.a()) {
                XB xb = this.V;
                xb.getClass();
                if (copyOf.length != 0) {
                    C3886ei c3886ei = (C3886ei) xb.c;
                    c3886ei.h(copyOf);
                    xb.a += copyOf.length;
                    while (xb.a > 128000 && c3886ei.P > 1) {
                        xb.a -= ((byte[]) c3886ei.o()).length;
                        xb.b += r14.length;
                    }
                }
            } else {
                if (!((C3886ei) this.V.c).isEmpty()) {
                    XB xb2 = this.V;
                    int i = xb2.a;
                    long j = xb2.b;
                    while (true) {
                        C3886ei c3886ei2 = (C3886ei) xb2.c;
                        if (!(!c3886ei2.isEmpty())) {
                            break;
                        }
                        interfaceC8166vo2.b((byte[]) c3886ei2.o());
                    }
                    xb2.a = 0;
                    File file = W5.a;
                    long j2 = 32000;
                    long j3 = (i * 1000) / j2;
                    long elapsedRealtime = SystemClock.elapsedRealtime() - this.W;
                    String f = j > 0 ? AbstractC1815Rl1.f((j * 1000) / j2, ", ", " ms too old and dropped") : "";
                    StringBuilder f2 = AbstractC8232w42.f(j3, "EARS caught up — ", " ms kept from before the transcriber was ready (");
                    f2.append(elapsedRealtime);
                    f2.append(" ms after open");
                    f2.append(f);
                    AbstractC8195vw.y(f2, ")");
                }
                interfaceC8166vo2.b(copyOf);
            }
        }
        return C0589Fq2.a;
    }
}
