package defpackage;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* renamed from: At1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0080At1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C6906qm R;
    public Object S;
    public RC1 T;
    public RC1 U;
    public int V;
    public int W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ EnumC0392Dt1 b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ J92 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0080At1(Context context, String str, EnumC0392Dt1 enumC0392Dt1, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.Z = context;
        this.a0 = str;
        this.b0 = enumC0392Dt1;
        this.c0 = z;
        this.d0 = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0080At1) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0080At1 c0080At1 = new C0080At1(this.Z, this.a0, this.b0, this.c0, (InterfaceC1367Nd1) this.d0, cs);
        c0080At1.Y = obj;
        return c0080At1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:1|2|(8:(1:(14:6|7|8|9|10|11|(1:13)(4:26|27|28|29)|14|15|(1:17)|18|(1:20)(1:24)|21|22)(2:38|39))(4:40|41|42|43)|32|15|(0)|18|(0)(0)|21|22)(4:110|111|112|(1:114)(1:115))|44|45|46|47|49|50|51|52|53|54|(2:89|90)|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|(1:72)(11:73|10|11|(0)(0)|14|15|(0)|18|(0)(0)|21|22)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0164, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0165, code lost:
    
        r21 = r4;
        r22 = r5;
        r23 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x015e, code lost:
    
        r6 = r7;
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0160, code lost:
    
        r7 = r11;
        r10 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x016c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x016d, code lost:
    
        r21 = r4;
        r22 = r5;
        r23 = r8;
        r2 = r9;
        r6 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0145, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0146, code lost:
    
        r3 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0148, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x014d, code lost:
    
        r23 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0150, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0151, code lost:
    
        r22 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00cc, code lost:
    
        if (r14 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x015a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x015b, code lost:
    
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0154, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0155, code lost:
    
        r21 = r4;
        r22 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0127 A[Catch: CancellationException -> 0x0040, all -> 0x0143, TryCatch #1 {CancellationException -> 0x0040, blocks: (B:8:0x0028, B:11:0x0123, B:13:0x0127, B:26:0x0138, B:29:0x013c, B:42:0x005b, B:45:0x00a5, B:47:0x00ac, B:50:0x00b2, B:52:0x00b8, B:53:0x00ba, B:54:0x00c0, B:90:0x00c6, B:57:0x00dd, B:60:0x00e1, B:63:0x00e5, B:66:0x00e9, B:69:0x00ed, B:112:0x0088), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0138 A[Catch: CancellationException -> 0x0040, all -> 0x0143, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0040, blocks: (B:8:0x0028, B:11:0x0123, B:13:0x0127, B:26:0x0138, B:29:0x013c, B:42:0x005b, B:45:0x00a5, B:47:0x00ac, B:50:0x00b2, B:52:0x00b8, B:53:0x00ba, B:54:0x00c0, B:90:0x00c6, B:57:0x00dd, B:60:0x00e1, B:63:0x00e5, B:66:0x00e9, B:69:0x00ed, B:112:0x0088), top: B:2:0x0010 }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        RC1 rc1;
        C6906qm c6906qm;
        int i;
        boolean z;
        J92 j92;
        String str;
        RC1 rc12;
        RC1 rc13;
        int i2;
        int i3;
        Object a;
        RC1 rc14;
        RC1 rc15;
        C6906qm c6906qm2;
        int i4;
        C6906qm c6906qm3;
        M30 m30;
        Object h;
        C6906qm c6906qm4;
        RC1 rc16;
        C1727Qp1 c1727Qp1;
        C1727Qp1 c1727Qp12;
        QY1 qy1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i5 = this.X;
        M30 m302 = M30.N;
        boolean z2 = this.c0;
        J92 j922 = this.d0;
        String str2 = this.a0;
        try {
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = this.W;
                    i3 = this.V;
                    rc16 = this.U;
                    rc12 = this.T;
                    c6906qm4 = (C6906qm) this.S;
                    c6906qm = this.R;
                    rc13 = (RC1) this.Y;
                    try {
                        LX2.c(obj);
                        m30 = m302;
                        z = z2;
                        j92 = j922;
                        str = str2;
                        h = obj;
                        try {
                            qy1 = (QY1) h;
                            if (qy1 == null) {
                                c1727Qp1 = new C1727Qp1(qy1.a, qy1.b);
                                m302 = m30;
                            } else {
                                m302 = m30;
                                try {
                                    c1727Qp1 = new C1727Qp1(c6906qm4, m302);
                                } catch (Throwable th) {
                                    th = th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            m302 = m30;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z = z2;
                        j92 = j922;
                        str = str2;
                    }
                    rc16.setValue(c1727Qp1);
                    c1727Qp12 = (C1727Qp1) rc13.O.getValue();
                    if (c1727Qp12 == null) {
                        c1727Qp12 = new C1727Qp1(c6906qm, m302);
                    }
                    C6906qm c6906qm5 = (C6906qm) c1727Qp12.N;
                    Set set = (Set) c1727Qp12.O;
                    File file = W5.a;
                    String str3 = !AbstractC2396Xa2.p(str) ? "(default)" : str;
                    String str4 = c6906qm5.a;
                    boolean e = AbstractC0570Fm.e(set);
                    int size = set.size();
                    String lowerCase = ((EnumC2336Wl2) j92.getValue()).name().toLowerCase(Locale.ROOT);
                    StringBuilder sb = new StringBuilder("AVATAR home resolve wanted=");
                    sb.append((Object) str3);
                    sb.append(" shown=");
                    sb.append(str4);
                    sb.append(" usable=");
                    sb.append(e);
                    sb.append(" clips=");
                    sb.append(size);
                    sb.append(" catalog=");
                    AbstractC8195vw.t(i3, " tier=", lowerCase, " freeOnly=", sb);
                    sb.append(z);
                    sb.append(" candidates=");
                    sb.append(i2);
                    W5.c(sb.toString());
                    return C0589Fq2.a;
                }
                i2 = this.W;
                int i6 = this.V;
                RC1 rc17 = this.T;
                RC1 rc18 = (RC1) this.S;
                C6906qm c6906qm6 = this.R;
                RC1 rc19 = (RC1) this.Y;
                try {
                    LX2.c(obj);
                    rc15 = rc19;
                    c6906qm2 = c6906qm6;
                    rc14 = rc18;
                    i4 = i6;
                    a = obj;
                    i = i2;
                    rc1 = rc17;
                } catch (Throwable th4) {
                    th = th4;
                    z = z2;
                    j92 = j922;
                    i3 = i6;
                    str = str2;
                    rc12 = rc18;
                    c6906qm = c6906qm6;
                    rc13 = rc19;
                }
                File file2 = W5.a;
                W5.c("AVATAR home resolve failed " + th.getClass().getSimpleName() + " -> orb");
                c1727Qp1 = new C1727Qp1(c6906qm, m302);
                rc16 = rc12;
                rc16.setValue(c1727Qp1);
                c1727Qp12 = (C1727Qp1) rc13.O.getValue();
                if (c1727Qp12 == null) {
                }
                C6906qm c6906qm52 = (C6906qm) c1727Qp12.N;
                Set set2 = (Set) c1727Qp12.O;
                File file3 = W5.a;
                if (!AbstractC2396Xa2.p(str)) {
                }
                String str42 = c6906qm52.a;
                boolean e2 = AbstractC0570Fm.e(set2);
                int size2 = set2.size();
                String lowerCase2 = ((EnumC2336Wl2) j92.getValue()).name().toLowerCase(Locale.ROOT);
                StringBuilder sb2 = new StringBuilder("AVATAR home resolve wanted=");
                sb2.append((Object) str3);
                sb2.append(" shown=");
                sb2.append(str42);
                sb2.append(" usable=");
                sb2.append(e2);
                sb2.append(" clips=");
                sb2.append(size2);
                sb2.append(" catalog=");
                AbstractC8195vw.t(i3, " tier=", lowerCase2, " freeOnly=", sb2);
                sb2.append(z);
                sb2.append(" candidates=");
                sb2.append(i2);
                W5.c(sb2.toString());
                return C0589Fq2.a;
            }
            LX2.c(obj);
            rc1 = (RC1) this.Y;
            c6906qm = (C6906qm) SK.K(C4905im.b);
            i = 0;
            try {
                C6656pm c6656pm = C6656pm.a;
                Context context = this.Z;
                this.Y = rc1;
                this.R = c6906qm;
                this.S = rc1;
                this.T = rc1;
                this.V = 0;
                this.W = 0;
                this.X = 1;
                a = c6656pm.a(context, this);
                if (a == enumC7579tT) {
                    return enumC7579tT;
                }
                rc14 = rc1;
                rc15 = rc14;
                c6906qm2 = c6906qm;
                i4 = 0;
            } catch (Throwable th5) {
                th = th5;
                z = z2;
                j92 = j922;
                str = str2;
                rc12 = rc1;
                rc13 = rc12;
                i2 = 0;
                i3 = 0;
            }
            List list = (List) a;
            int size3 = list.size();
            C4905im c4905im = C4905im.a;
            c6906qm = C4905im.a(str2, list);
            EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) j922.getValue();
            List c = C4905im.c(list, str2, this.b0.N, enumC2336Wl2);
            i = c.size();
            if (z2) {
                try {
                    c6906qm3 = (C6906qm) SK.M(c);
                } catch (Throwable th6) {
                    th = th6;
                    z = z2;
                    j92 = j922;
                    i3 = size3;
                    str = str2;
                    i2 = i;
                    rc12 = rc14;
                    rc13 = rc15;
                    File file22 = W5.a;
                    W5.c("AVATAR home resolve failed " + th.getClass().getSimpleName() + " -> orb");
                    c1727Qp1 = new C1727Qp1(c6906qm, m302);
                    rc16 = rc12;
                    rc16.setValue(c1727Qp1);
                    c1727Qp12 = (C1727Qp1) rc13.O.getValue();
                    if (c1727Qp12 == null) {
                    }
                    C6906qm c6906qm522 = (C6906qm) c1727Qp12.N;
                    Set set22 = (Set) c1727Qp12.O;
                    File file32 = W5.a;
                    if (!AbstractC2396Xa2.p(str)) {
                    }
                    String str422 = c6906qm522.a;
                    boolean e22 = AbstractC0570Fm.e(set22);
                    int size22 = set22.size();
                    String lowerCase22 = ((EnumC2336Wl2) j92.getValue()).name().toLowerCase(Locale.ROOT);
                    StringBuilder sb22 = new StringBuilder("AVATAR home resolve wanted=");
                    sb22.append((Object) str3);
                    sb22.append(" shown=");
                    sb22.append(str422);
                    sb22.append(" usable=");
                    sb22.append(e22);
                    sb22.append(" clips=");
                    sb22.append(size22);
                    sb22.append(" catalog=");
                    AbstractC8195vw.t(i3, " tier=", lowerCase22, " freeOnly=", sb22);
                    sb22.append(z);
                    sb22.append(" candidates=");
                    sb22.append(i2);
                    W5.c(sb22.toString());
                    return C0589Fq2.a;
                }
            }
            c6906qm3 = c6906qm;
            LV lv = AbstractC7349sY.b;
            z = z2;
            j92 = j922;
            str = str2;
            m30 = m302;
            C6906qm c6906qm7 = c6906qm3;
            C9185zt1 c9185zt1 = new C9185zt1(list, this.a0, this.b0, enumC2336Wl2, this.Z, null);
            this.Y = rc15;
            this.R = c6906qm;
            this.S = c6906qm7;
            this.T = rc14;
            this.U = rc1;
            this.V = size3;
            this.W = i;
            this.X = 2;
            h = KX2.h(lv, c9185zt1, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            i3 = size3;
            rc12 = rc14;
            rc13 = rc15;
            c6906qm4 = c6906qm7;
            rc16 = rc1;
            i2 = i;
            qy1 = (QY1) h;
            if (qy1 == null) {
            }
            rc16.setValue(c1727Qp1);
            c1727Qp12 = (C1727Qp1) rc13.O.getValue();
            if (c1727Qp12 == null) {
            }
            C6906qm c6906qm5222 = (C6906qm) c1727Qp12.N;
            Set set222 = (Set) c1727Qp12.O;
            File file322 = W5.a;
            if (!AbstractC2396Xa2.p(str)) {
            }
            String str4222 = c6906qm5222.a;
            boolean e222 = AbstractC0570Fm.e(set222);
            int size222 = set222.size();
            String lowerCase222 = ((EnumC2336Wl2) j92.getValue()).name().toLowerCase(Locale.ROOT);
            StringBuilder sb222 = new StringBuilder("AVATAR home resolve wanted=");
            sb222.append((Object) str3);
            sb222.append(" shown=");
            sb222.append(str4222);
            sb222.append(" usable=");
            sb222.append(e222);
            sb222.append(" clips=");
            sb222.append(size222);
            sb222.append(" catalog=");
            AbstractC8195vw.t(i3, " tier=", lowerCase222, " freeOnly=", sb222);
            sb222.append(z);
            sb222.append(" candidates=");
            sb222.append(i2);
            W5.c(sb222.toString());
            return C0589Fq2.a;
        } catch (CancellationException e3) {
            throw e3;
        }
    }
}
