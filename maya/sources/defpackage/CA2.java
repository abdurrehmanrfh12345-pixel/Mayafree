package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;

/* loaded from: classes.dex */
public final class CA2 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ WatchmanActivity R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CA2(WatchmanActivity watchmanActivity, CS cs) {
        super(cs);
        this.R = watchmanActivity;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        return WatchmanActivity.n(this.R, null, null, this);
    }
}
