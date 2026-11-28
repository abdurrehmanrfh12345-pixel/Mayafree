package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.BinderC1883Sc1;
import defpackage.RemoteCallbackListC1987Tc1;
import java.util.LinkedHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/MultiInstanceInvalidationService;", "Landroid/app/Service;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int N;
    public final LinkedHashMap O = new LinkedHashMap();
    public final RemoteCallbackListC1987Tc1 P = new RemoteCallbackListC1987Tc1(this);
    public final BinderC1883Sc1 Q = new BinderC1883Sc1(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.Q;
    }
}
