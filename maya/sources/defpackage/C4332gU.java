package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;

/* renamed from: gU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4332gU extends ContentObserver {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4332gU(C4181ft c4181ft, Handler handler) {
        super(handler);
        this.b = c4181ft;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        switch (this.a) {
            case 1:
                ((InterfaceC5262kC) this.b).o(C0589Fq2.a);
                return;
            default:
                super.onChange(z, uri);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4332gU(AbstractC4834iU abstractC4834iU) {
        super(new Handler());
        this.b = abstractC4834iU;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                AbstractC4834iU abstractC4834iU = (AbstractC4834iU) this.b;
                if (!abstractC4834iU.O || (cursor = abstractC4834iU.P) == null || cursor.isClosed()) {
                    return;
                }
                abstractC4834iU.N = abstractC4834iU.P.requery();
                return;
            default:
                super.onChange(z);
                return;
        }
    }
}
