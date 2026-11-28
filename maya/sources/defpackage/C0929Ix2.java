package defpackage;

import android.media.AudioRecord;
import java.io.File;

/* renamed from: Ix2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0929Ix2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long[] R;
    public int S;
    public int T;
    public int U;
    public long V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ C1552Ox2 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ InterfaceC1974Sz0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0929Ix2(C1552Ox2 c1552Ox2, int i, F82 f82, CS cs) {
        super(2, cs);
        this.Y = c1552Ox2;
        this.Z = i;
        this.a0 = f82;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0929Ix2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0929Ix2 c0929Ix2 = new C0929Ix2(this.Y, this.Z, (F82) this.a0, cs);
        c0929Ix2.X = obj;
        return c0929Ix2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0044  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x005b -> B:11:0x005c). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        InterfaceC7329sT interfaceC7329sT;
        long[] jArr;
        int i2;
        AudioRecord audioRecord;
        int i3 = 1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = this.W;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        int i5 = this.Z;
        C1552Ox2 c1552Ox2 = this.Y;
        if (i4 == 0) {
            LX2.c(obj);
            i = 7;
            interfaceC7329sT = (InterfaceC7329sT) this.X;
            jArr = C1552Ox2.U2;
            i2 = 0;
            audioRecord = null;
            if (i2 < i) {
            }
            if (audioRecord == null) {
            }
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    LX2.c(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = this.V;
            i2 = this.U;
            i = this.T;
            int i6 = this.S;
            jArr = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.X;
            LX2.c(obj);
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                return c0589Fq2;
            }
            long[] jArr2 = C1552Ox2.U2;
            AudioRecord b0 = c1552Ox2.b0(i5);
            if (b0 == null) {
                File file = W5.a;
                W5.c("MIC open retry n=" + (i2 + 1) + " after_ms=" + j + " — busy");
                i3 = 1;
                if (i2 == 1) {
                    c1552Ox2.i.l("Mic abhi kisi aur app (ya call) ke paas hai — main thodi der koshish karti rahungi, tum bolte raho.");
                    i3 = 1;
                }
                i2 = i6 + 1;
                audioRecord = b0;
                if (i2 < i) {
                    j = jArr[i2];
                    this.X = interfaceC7329sT;
                    this.R = jArr;
                    this.S = i2;
                    this.T = i;
                    this.U = i2;
                    this.V = j;
                    this.W = i3;
                    if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i6 = i2;
                    if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    }
                }
                if (audioRecord == null) {
                    long[] jArr3 = C1552Ox2.U2;
                    c1552Ox2.W("open", "Mic nahi khul paaya — koi aur app mic use kar rahi hai?");
                    return c0589Fq2;
                }
                long[] jArr4 = C1552Ox2.U2;
                c1552Ox2.s(audioRecord);
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                    c1552Ox2.x(audioRecord);
                    return c0589Fq2;
                }
                this.X = null;
                this.R = null;
                this.W = 2;
                return C1552Ox2.c(c1552Ox2, interfaceC7329sT, i5, (F82) this.a0, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
            }
            audioRecord = b0;
            if (audioRecord == null) {
            }
        }
    }
}
