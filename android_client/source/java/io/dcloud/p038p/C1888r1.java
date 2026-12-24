package io.dcloud.p038p;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.weex.p022el.parse.Operators;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.r1 */
/* loaded from: classes2.dex */
public class C1888r1 {

    /* renamed from: c */
    private static C1888r1 f2297c;

    /* renamed from: a */
    private final String f2298a = "UNIAPP_HostPicker_0817";

    /* renamed from: b */
    private final String f2299b = "SP_LAST_SUIT_HOST_NAME_0817";

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.r1$a */
    public static class a implements Comparable, Cloneable {

        /* renamed from: a */
        String f2300a;

        /* renamed from: b */
        EnumC2709a f2301b;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.p.r1$a$a, reason: collision with other inner class name */
        public enum EnumC2709a {
            NORMAL(0),
            FIRST(1),
            BACKUP(-1);


            /* renamed from: a */
            int f2306a;

            EnumC2709a(int i) {
                this.f2306a = i;
            }
        }

        public a(String str, EnumC2709a enumC2709a) {
            EnumC2709a enumC2709a2 = EnumC2709a.NORMAL;
            this.f2300a = str;
            this.f2301b = enumC2709a;
        }

        /* renamed from: a */
        public String m2626a() {
            String str = "";
            if (TextUtils.isEmpty(this.f2300a)) {
                return "";
            }
            try {
                str = new String(Base64.decode(this.f2300a.getBytes("UTF-8"), 2), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            return AbstractC1903t4.m2722d(str);
        }

        /* renamed from: b */
        public boolean m2627b() {
            return !TextUtils.isEmpty(this.f2300a);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (TextUtils.isEmpty(aVar.f2300a)) {
                return false;
            }
            return aVar.f2300a.equals(this.f2300a);
        }

        public int hashCode() {
            return this.f2300a.hashCode();
        }

        public String toString() {
            return "Host{hostUrl='" + this.f2300a + "', priority=" + this.f2301b + Operators.BLOCK_END;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public a m3742clone() {
            return new a(this.f2300a, this.f2301b);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            if (aVar == null) {
                return 1;
            }
            return aVar.f2301b.f2306a - this.f2301b.f2306a;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.r1$b */
    public interface b {
        /* renamed from: a */
        void mo1851a(a aVar);

        /* renamed from: b */
        boolean mo1852b(a aVar);

        void onNoOnePicked();
    }

    private C1888r1() {
    }

    /* renamed from: a */
    private void m2623a(Context context, List list, String str) {
        String str2 = "SP_LAST_SUIT_HOST_NAME_0817" + str;
        SharedPreferences sharedPreferences = context.getSharedPreferences("UNIAPP_HostPicker_0817", 0);
        String string = sharedPreferences.getString(str2, "");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (!aVar.m2627b()) {
                throw new RuntimeException("error format host");
            }
            if (!TextUtils.isEmpty(string)) {
                if (string.equals(aVar.f2300a)) {
                    aVar.f2301b = a.EnumC2709a.FIRST;
                } else {
                    aVar.f2301b = a.EnumC2709a.NORMAL;
                }
            }
        }
        sharedPreferences.edit().remove(str2).apply();
    }

    /* renamed from: a */
    public static C1888r1 m2622a() {
        if (f2297c == null) {
            synchronized (C1888r1.class) {
                if (f2297c == null) {
                    f2297c = new C1888r1();
                }
            }
        }
        return f2297c;
    }

    /* renamed from: a */
    public void m2624a(Context context, List list, String str, b bVar) {
        if (list != null && !list.isEmpty()) {
            m2623a(context, list, str);
            Collections.sort(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (bVar.mo1852b(aVar)) {
                    if (aVar.f2301b != a.EnumC2709a.BACKUP) {
                        context.getSharedPreferences("UNIAPP_HostPicker_0817", 0).edit().putString("SP_LAST_SUIT_HOST_NAME_0817" + str, aVar.f2300a).apply();
                    }
                    bVar.mo1851a(aVar);
                    return;
                }
            }
            bVar.onNoOnePicked();
            return;
        }
        throw new RuntimeException("call initHosts first");
    }
}
