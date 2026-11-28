package com.getmaya.android.data.wiki;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.AbstractC1815Rl1;
import defpackage.BD2;
import defpackage.C8768yD2;
import defpackage.CJ0;
import defpackage.CS;
import defpackage.EnumC7579tT;
import defpackage.ID2;
import defpackage.LX2;
import defpackage.RK1;
import defpackage.SK1;
import defpackage.W5;
import defpackage.YK1;
import java.io.File;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/getmaya/android/data/wiki/WikiWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class WikiWorker extends CoroutineWorker {
    public WikiWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(2:3|(11:5|6|7|(1:(1:10)(2:28|29))(3:30|31|(1:33))|11|12|(4:14|(1:16)(1:20)|(1:18)|19)|21|(1:23)|24|25))|36|6|7|(0)(0)|11|12|(0)|21|(0)|24|25) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0027, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0047, code lost:
    
        r6 = new defpackage.RK1(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        ID2 id2;
        int i;
        Object rk1;
        Throwable a;
        if (cs instanceof ID2) {
            id2 = (ID2) cs;
            int i2 = id2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                id2.S = i2 - Integer.MIN_VALUE;
                Object obj = id2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = id2.S;
                if (i != 0) {
                    LX2.c(obj);
                    BD2 bd2 = new BD2(this.N);
                    id2.S = 1;
                    obj = bd2.c(id2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                rk1 = (C8768yD2) obj;
                if (!(rk1 instanceof RK1)) {
                    C8768yD2 c8768yD2 = (C8768yD2) rk1;
                    File file = W5.a;
                    int i3 = c8768yD2.a;
                    String str = c8768yD2.d;
                    String g = str != null ? AbstractC1815Rl1.g(" (", str, ")") : null;
                    if (g == null) {
                        g = "";
                    }
                    StringBuilder h = AbstractC1815Rl1.h("WIKI worker — attempted=", i3, " written=");
                    h.append(c8768yD2.b);
                    h.append(" consumed=");
                    h.append(c8768yD2.c);
                    h.append(g);
                    W5.c(h.toString());
                }
                a = SK1.a(rk1);
                if (a != null) {
                    File file2 = W5.a;
                    YK1.d("WIKI worker failed: ", a.getMessage());
                }
                return CJ0.a();
            }
        }
        id2 = new ID2(this, cs);
        Object obj2 = id2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = id2.S;
        if (i != 0) {
        }
        rk1 = (C8768yD2) obj2;
        if (!(rk1 instanceof RK1)) {
        }
        a = SK1.a(rk1);
        if (a != null) {
        }
        return CJ0.a();
    }
}
