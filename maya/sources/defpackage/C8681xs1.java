package defpackage;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import com.getmaya.android.R;

/* renamed from: xs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8681xs1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C1631Pr1 U;
    public final /* synthetic */ Uri V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8681xs1(Context context, C1631Pr1 c1631Pr1, Uri uri, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c1631Pr1;
        this.V = uri;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8681xs1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8681xs1 c8681xs1 = new C8681xs1(this.T, this.U, this.V, cs);
        c8681xs1.S = obj;
        return c8681xs1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Uri uri = this.V;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C1631Pr1 c1631Pr1 = this.U;
        Context context = this.T;
        if (i == 0) {
            LX2.c(obj);
            try {
                context.getContentResolver().takePersistableUriPermission(uri, 1);
            } catch (Throwable unused) {
            }
            LV lv = AbstractC7349sY.b;
            C8431ws1 c8431ws1 = new C8431ws1(c1631Pr1, uri, null);
            this.R = 1;
            obj = KX2.h(lv, c8431ws1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        C3673dr1 c3673dr1 = (C3673dr1) obj;
        if (c3673dr1 == null) {
            Toast.makeText(context, AbstractC8320wQ2.h(context, R.string.system_pcwork_share_unreadable, new Object[0]), 0).show();
        } else {
            this.R = 2;
            if (c1631Pr1.C(c3673dr1, "", this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
