package com.getmaya.android.notify;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.C0589Fq2;
import defpackage.C5888mh1;
import defpackage.C6138nh1;
import defpackage.CJ0;
import defpackage.CS;
import defpackage.EnumC7579tT;
import defpackage.LX2;
import defpackage.SK1;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/getmaya/android/notify/NoticeWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class NoticeWorker extends CoroutineWorker {
    public NoticeWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:20|21))(3:22|23|(1:25))|11|12|(2:14|15)(2:17|18)))|28|6|7|(0)(0)|11|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0027, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
    
        r5 = new defpackage.RK1(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        C6138nh1 c6138nh1;
        int i;
        if (cs instanceof C6138nh1) {
            c6138nh1 = (C6138nh1) cs;
            int i2 = c6138nh1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6138nh1.S = i2 - Integer.MIN_VALUE;
                Object obj = c6138nh1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6138nh1.S;
                if (i != 0) {
                    LX2.c(obj);
                    C5888mh1 o = C5888mh1.k.o(this.N);
                    c6138nh1.S = 1;
                    if (o.b(true, c6138nh1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Object rk1 = C0589Fq2.a;
                return SK1.a(rk1) == null ? new Object() : CJ0.a();
            }
        }
        c6138nh1 = new C6138nh1(this, cs);
        Object obj2 = c6138nh1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6138nh1.S;
        if (i != 0) {
        }
        Object rk12 = C0589Fq2.a;
        if (SK1.a(rk12) == null) {
        }
    }
}
