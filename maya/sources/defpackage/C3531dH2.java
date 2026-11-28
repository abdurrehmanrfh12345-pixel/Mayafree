package defpackage;

import java.io.IOException;

/* renamed from: dH2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3531dH2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ QG1 O;
    public final /* synthetic */ long P;
    public final /* synthetic */ TG1 Q;
    public final /* synthetic */ InterfaceC5434kt R;
    public final /* synthetic */ TG1 S;
    public final /* synthetic */ TG1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3531dH2(QG1 qg1, long j, TG1 tg1, PE1 pe1, TG1 tg12, TG1 tg13) {
        super(2);
        this.O = qg1;
        this.P = j;
        this.Q = tg1;
        this.R = pe1;
        this.S = tg12;
        this.T = tg13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int intValue = ((Number) obj).intValue();
        long longValue = ((Number) obj2).longValue();
        if (intValue == 1) {
            QG1 qg1 = this.O;
            if (qg1.N) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            qg1.N = true;
            if (longValue < this.P) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            TG1 tg1 = this.Q;
            long j = tg1.N;
            InterfaceC5434kt interfaceC5434kt = this.R;
            if (j == 4294967295L) {
                j = interfaceC5434kt.Y();
            }
            tg1.N = j;
            TG1 tg12 = this.S;
            tg12.N = tg12.N == 4294967295L ? interfaceC5434kt.Y() : 0L;
            TG1 tg13 = this.T;
            tg13.N = tg13.N == 4294967295L ? interfaceC5434kt.Y() : 0L;
        }
        return C0589Fq2.a;
    }
}
