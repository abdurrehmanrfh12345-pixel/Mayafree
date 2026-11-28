package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;

/* renamed from: y52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8736y52 extends DS {
    public Context Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ SocialAlarmReceiver S;
    public int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8736y52(SocialAlarmReceiver socialAlarmReceiver, CS cs) {
        super(cs);
        this.S = socialAlarmReceiver;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.R = obj;
        this.T |= Integer.MIN_VALUE;
        AS as = SocialAlarmReceiver.a;
        return this.S.d(null, this);
    }
}
