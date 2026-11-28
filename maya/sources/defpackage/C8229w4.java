package defpackage;

import android.content.Context;
import androidx.compose.material3.internal.a;
import org.json.JSONObject;

/* renamed from: w4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8229w4 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8229w4(Object obj, Object obj2, Object obj3, CS cs, int i) {
        super(1, cs);
        this.R = i;
        this.T = obj;
        this.U = obj2;
        this.V = obj3;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.R) {
            case 0:
                return new C8229w4((Context) this.T, (C6906qm) this.U, (InterfaceC1367Nd1) this.V, (CS) obj, 0).u(C0589Fq2.a);
            case 1:
                return new C8229w4((C6027nF2) this.T, this.U, (InterfaceC1167Lf0) this.V, (CS) obj, 1).u(C0589Fq2.a);
            case 2:
                GU0 gu0 = (GU0) ((InterfaceC0439Ef0) this.V);
                return new C8229w4((C0204By1) this.T, (C0623Fz0) this.U, gu0, (CS) obj, 2).u(C0589Fq2.a);
            case 3:
                return new C8229w4((C0204By1) this.T, (String) this.U, (InterfaceC1367Nd1) this.V, (CS) obj, 3).u(C0589Fq2.a);
            case 4:
                return new C8229w4((C2723a32) this.T, (String) this.U, (String) this.V, (CS) obj, 4).u(C0589Fq2.a);
            case 5:
                return new C8229w4((C2723a32) this.T, (C6100nY) this.U, (String) this.V, (CS) obj, 5).u(C0589Fq2.a);
            case 6:
                return new C8229w4((C2723a32) this.T, (C8970z12) this.U, (String) this.V, (CS) obj, 6).u(C0589Fq2.a);
            default:
                return new C8229w4((InterfaceC6659pm2) this.T, (String) this.U, (JSONObject) this.V, (CS) obj, 7).u(C0589Fq2.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00de, code lost:
    
        if (r14 == r5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0116, code lost:
    
        if (r14 == r5) goto L73;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object obj2 = this.V;
        Object obj3 = this.U;
        Object obj4 = this.T;
        Object obj5 = EnumC7579tT.N;
        int i = 1;
        switch (this.R) {
            case 0:
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    C0021Ae2 c0021Ae2 = C1401Nm.a;
                    C6975r3 c6975r3 = new C6975r3((InterfaceC1367Nd1) obj2, 2);
                    this.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C1297Mm((Context) obj4, (C6906qm) obj3, c6975r3, null), this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 1:
                int i3 = this.S;
                if (i3 == 0) {
                    LX2.c(obj);
                    C6027nF2 c6027nF2 = (C6027nF2) obj4;
                    c6027nF2.v(obj3);
                    C6750q9 c6750q9 = new C6750q9(c6027nF2, i);
                    C7499t9 c7499t9 = new C7499t9((InterfaceC1167Lf0) obj2, c6027nF2, null);
                    this.S = 1;
                    if (a.a(c6750q9, c7499t9, this) == obj5) {
                        return obj5;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 2:
                int i4 = this.S;
                if (i4 == 0) {
                    LX2.c(obj);
                    String str = ((C0623Fz0) obj3).a;
                    this.S = 1;
                    C0555Fi0 c0555Fi0 = C0204By1.Y;
                    obj = ((C0204By1) obj4).d(str, true, 0L, this);
                    break;
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                obj5 = (AbstractC4701hx1) obj;
                if (obj5 instanceof C4199fx1) {
                    ((InterfaceC0439Ef0) obj2).a();
                }
                return obj5;
            case 3:
                int i5 = this.S;
                if (i5 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = ((C0204By1) obj4).b((String) obj3, this);
                    break;
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                obj5 = (AbstractC4701hx1) obj;
                if (obj5 instanceof C4199fx1) {
                    ((InterfaceC1367Nd1) obj2).setValue("");
                }
                return obj5;
            case 4:
                int i6 = this.S;
                if (i6 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    C2723a32 c2723a32 = (C2723a32) obj4;
                    c2723a32.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C3220c22(null, c2723a32, (String) obj3, (String) obj2), this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 5:
                int i7 = this.S;
                if (i7 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    C2723a32 c2723a322 = (C2723a32) obj4;
                    c2723a322.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C3471d22((C6100nY) obj3, c2723a322, (String) obj2, null), this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 6:
                int i8 = this.S;
                if (i8 == 0) {
                    LX2.c(obj);
                    String str2 = ((C8970z12) obj3).a;
                    this.S = 1;
                    C2723a32 c2723a323 = (C2723a32) obj4;
                    c2723a323.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C6725q22(null, c2723a323, str2, (String) obj2), this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            default:
                int i9 = this.S;
                if (i9 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = ((InterfaceC6659pm2) obj4).c((String) obj3, (JSONObject) obj2, this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
        }
    }
}
