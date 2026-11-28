package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Collections;
import java.util.Locale;

/* renamed from: kG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5280kG1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ EnumC7197rw1 S;
    public final /* synthetic */ C7029rG1 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5280kG1(EnumC7197rw1 enumC7197rw1, C7029rG1 c7029rG1, Context context, CS cs) {
        super(2, cs);
        this.S = enumC7197rw1;
        this.T = c7029rG1;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5280kG1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5280kG1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            File file = W5.a;
            EnumC7197rw1 enumC7197rw1 = this.S;
            String lowerCase = enumC7197rw1.name().toLowerCase(Locale.ROOT);
            C7029rG1 c7029rG1 = this.T;
            W5.c("SOCIAL reel editor-only " + lowerCase + " mime=" + c7029rG1.c);
            IG1 ig1 = new IG1(this.U.getApplicationContext(), Collections.singletonList(enumC7197rw1), c7029rG1);
            C4278gG1 c4278gG1 = C4278gG1.h;
            C4278gG1 d = AbstractC4088fV2.d(enumC7197rw1);
            this.R = 1;
            obj = ig1.e(d, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
