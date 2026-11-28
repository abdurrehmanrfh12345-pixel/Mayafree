package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* renamed from: xF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C8525xF1 {
    public final /* synthetic */ CP2 a;

    public /* synthetic */ C8525xF1(CP2 cp2) {
        this.a = cp2;
    }

    public final MediaMuxer a(int i, C1653Px c1653Px) {
        Uri uri = Uri.EMPTY;
        CP2 cp2 = this.a;
        if (!(cp2 instanceof C4744i71)) {
            throw new AssertionError("Invalid output options type: ".concat(cp2.getClass().getSimpleName()));
        }
        C7651tl c7651tl = ((C4744i71) cp2).O;
        ContentValues contentValues = c7651tl.e;
        ContentResolver contentResolver = c7651tl.c;
        ContentValues contentValues2 = new ContentValues(contentValues);
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues2.put("is_pending", (Integer) 1);
        }
        try {
            Uri insert = contentResolver.insert(c7651tl.d, contentValues2);
            if (insert == null) {
                throw new IOException("Unable to create MediaStore entry.");
            }
            ParcelFileDescriptor openFileDescriptor = contentResolver.openFileDescriptor(insert, "rw");
            MediaMuxer a = AbstractC1989Td.a(openFileDescriptor.getFileDescriptor(), i);
            openFileDescriptor.close();
            ((EF1) c1653Px.b).F = insert;
            return a;
        } catch (RuntimeException e) {
            throw new IOException("Unable to create MediaStore entry by " + e, e);
        }
    }
}
