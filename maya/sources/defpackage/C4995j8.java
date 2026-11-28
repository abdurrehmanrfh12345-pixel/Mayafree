package defpackage;

import android.content.Context;

/* renamed from: j8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4995j8 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public Context S;
    public String T;
    public int U;
    public boolean V;
    public int W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4995j8(Context context, int i, String str, boolean z, CS cs) {
        super(2, cs);
        this.X = context;
        this.Y = i;
        this.Z = str;
        this.a0 = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4995j8) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4995j8(this.X, this.Y, this.Z, this.a0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        Context context;
        int i;
        String str;
        boolean z;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.W;
        if (i2 == 0) {
            LX2.c(obj);
            c4625he1 = C5496l8.h;
            this.R = c4625he1;
            context = this.X;
            this.S = context;
            String str2 = this.Z;
            this.T = str2;
            i = this.Y;
            this.U = i;
            boolean z2 = this.a0;
            this.V = z2;
            this.W = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            str = str2;
            z = z2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = this.V;
            i = this.U;
            str = this.T;
            context = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            return C5496l8.c(i, context, str, z);
        } finally {
            c4625he1.f(null);
        }
    }
}
