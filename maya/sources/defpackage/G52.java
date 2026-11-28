package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;

/* loaded from: classes.dex */
public final class G52 extends DS {
    public SocialAlarmReceiver Q;
    public Context R;
    public Object S;
    public Object T;
    public Object U;
    public String V;
    public /* synthetic */ Object W;
    public final /* synthetic */ SocialAlarmReceiver X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G52(SocialAlarmReceiver socialAlarmReceiver, CS cs) {
        super(cs);
        this.X = socialAlarmReceiver;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return SocialAlarmReceiver.b(this.X, null, null, null, this);
    }
}
