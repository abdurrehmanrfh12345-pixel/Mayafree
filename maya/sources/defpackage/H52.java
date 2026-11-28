package defpackage;

import com.getmaya.android.social.SocialAlarmReceiver;

/* loaded from: classes.dex */
public final class H52 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ SocialAlarmReceiver R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H52(SocialAlarmReceiver socialAlarmReceiver, CS cs) {
        super(cs);
        this.R = socialAlarmReceiver;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        return SocialAlarmReceiver.c(this.R, null, null, this);
    }
}
