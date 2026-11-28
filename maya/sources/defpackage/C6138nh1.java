package defpackage;

import com.getmaya.android.notify.NoticeWorker;

/* renamed from: nh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6138nh1 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ NoticeWorker R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6138nh1(NoticeWorker noticeWorker, CS cs) {
        super(cs);
        this.R = noticeWorker;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        return this.R.f(this);
    }
}
