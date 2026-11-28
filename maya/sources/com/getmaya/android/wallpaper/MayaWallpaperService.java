package com.getmaya.android.wallpaper;

import android.service.wallpaper.WallpaperService;
import defpackage.AbstractC8066vP2;
import defpackage.C6906qm;
import defpackage.E61;
import defpackage.M92;
import defpackage.W5;
import java.io.File;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/wallpaper/MayaWallpaperService;", "Landroid/service/wallpaper/WallpaperService;", "<init>", "()V", "E61", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MayaWallpaperService extends WallpaperService {
    public static volatile C6906qm N;
    public static final M92 O;
    public static final M92 P;

    static {
        M92 b = AbstractC8066vP2.b(0);
        O = b;
        P = b;
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        File file = W5.a;
        W5.b(getApplicationContext());
    }

    @Override // android.service.wallpaper.WallpaperService
    public final WallpaperService.Engine onCreateEngine() {
        return new E61(this);
    }
}
