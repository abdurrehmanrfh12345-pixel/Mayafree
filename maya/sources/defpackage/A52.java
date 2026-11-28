package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;

/* loaded from: classes.dex */
public final class A52 extends DS {
    public Context Q;
    public String R;
    public /* synthetic */ Object S;
    public final /* synthetic */ SocialAlarmReceiver T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A52(SocialAlarmReceiver socialAlarmReceiver, CS cs) {
        super(cs);
        this.T = socialAlarmReceiver;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        AS as = SocialAlarmReceiver.a;
        return this.T.e(this, null, null);
    }
}
