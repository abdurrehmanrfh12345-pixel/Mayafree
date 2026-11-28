package defpackage;

import android.widget.Toast;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: jP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5064jP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MainActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5064jP0(MainActivity mainActivity, CS cs) {
        super(2, cs);
        this.S = mainActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5064jP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5064jP0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MainActivity mainActivity = this.S;
        if (i == 0) {
            LX2.c(obj);
            IW1 d = IW1.g.d(mainActivity.getApplicationContext());
            this.R = 1;
            obj = d.h(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if (((Number) obj).longValue() <= 0) {
            Toast.makeText(mainActivity, AbstractC8320wQ2.h(mainActivity, R.string.system_free_minutes_over, new Object[0]), 1).show();
            M92 m92 = MayaForegroundService.P6;
            Boolean bool = Boolean.TRUE;
            m92.getClass();
            m92.j(null, bool);
        } else {
            C1310Mp0 c1310Mp0 = MainActivity.k0;
            mainActivity.n();
        }
        return C0589Fq2.a;
    }
}
