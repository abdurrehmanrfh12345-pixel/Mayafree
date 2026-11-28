package defpackage;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Base64;
import com.getmaya.android.core.MayaForegroundService;
import java.io.ByteArrayOutputStream;

/* renamed from: f11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3966f11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3966f11(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3966f11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3966f11(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        String str2;
        LX2.c(obj);
        IG1 ig1 = IG1.i;
        Context applicationContext = this.R.getApplicationContext();
        IG1 ig12 = IG1.i;
        String str3 = null;
        if (ig12 != null) {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(applicationContext, ig12.c.a);
                    Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                    if (frameAtTime != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        frameAtTime.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
                        frameAtTime.recycle();
                        str = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    } else {
                        str = null;
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable unused2) {
                    }
                    throw th;
                }
            } catch (Exception unused3) {
            }
        }
        str = null;
        if (str != null) {
            return str;
        }
        MayaForegroundService mayaForegroundService = this.R;
        mayaForegroundService.getClass();
        try {
            ContentResolver contentResolver = mayaForegroundService.getContentResolver();
            Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Cursor query = contentResolver.query(uri, new String[]{"_id", "date_added"}, null, null, "date_added DESC");
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        Uri withAppendedId = ContentUris.withAppendedId(uri, query.getLong(query.getColumnIndexOrThrow("_id")));
                        MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                        mediaMetadataRetriever2.setDataSource(mayaForegroundService, withAppendedId);
                        Bitmap frameAtTime2 = mediaMetadataRetriever2.getFrameAtTime();
                        mediaMetadataRetriever2.release();
                        if (frameAtTime2 != null) {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            frameAtTime2.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream2);
                            frameAtTime2.recycle();
                            str2 = Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2);
                            PZ2.s(query, null);
                            str3 = str2;
                        }
                    }
                    str2 = null;
                    PZ2.s(query, null);
                    str3 = str2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        PZ2.s(query, th2);
                        throw th3;
                    }
                }
            }
        } catch (Exception unused4) {
        }
        return str3;
    }
}
