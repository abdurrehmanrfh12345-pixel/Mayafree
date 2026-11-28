package defpackage;

import android.content.Context;
import com.getmaya.android.MainActivity;
import java.util.List;
import org.json.JSONObject;

/* renamed from: cP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3310cP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MainActivity S;
    public final /* synthetic */ List T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3310cP0(MainActivity mainActivity, List list, String str, String str2, CS cs) {
        super(2, cs);
        this.S = mainActivity;
        this.T = list;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3310cP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3310cP0(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MainActivity mainActivity = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C3060bP0 c3060bP0 = new C3060bP0(mainActivity, this.T, null);
            this.R = 1;
            obj = KX2.h(lv, c3060bP0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        Context applicationContext = mainActivity.getApplicationContext();
        C0030Ah.N.i("shared_audio", new C6246o8(applicationContext, (JSONObject) obj, this.U, this.V, 21));
        return C0589Fq2.a;
    }
}
