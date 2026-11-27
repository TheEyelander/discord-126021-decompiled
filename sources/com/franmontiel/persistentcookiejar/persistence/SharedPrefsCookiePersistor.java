package com.franmontiel.persistentcookiejar.persistence;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.adjust.sdk.Constants;
import f0.Cookie;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"CommitPrefEdits"})
public class SharedPrefsCookiePersistor implements CookiePersistor {
    public final SharedPreferences a;

    public SharedPrefsCookiePersistor(Context context) {
        this.a = context.getSharedPreferences("CookiePersistence", 0);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // com.franmontiel.persistentcookiejar.persistence.CookiePersistor
    public void a(Collection<Cookie> collection) throws Throwable {
        ?? objectOutputStream;
        SharedPreferences.Editor editorEdit = this.a.edit();
        for (Cookie cookie : collection) {
            String strB = b(cookie);
            SerializableCookie serializableCookie = new SerializableCookie();
            serializableCookie.k = cookie;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ?? r5 = 0;
            string = null;
            string = null;
            String string = null;
            try {
                try {
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream.writeObject(serializableCookie);
                        try {
                            objectOutputStream.close();
                        } catch (IOException e) {
                            Log.d(SerializableCookie.j, "Stream not closed in encodeCookie", e);
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        StringBuilder sb = new StringBuilder(byteArray.length * 2);
                        int length = byteArray.length;
                        int i = 0;
                        objectOutputStream = objectOutputStream;
                        while (i < length) {
                            int i2 = byteArray[i] & 255;
                            if (i2 < 16) {
                                sb.append('0');
                            }
                            String hexString = Integer.toHexString(i2);
                            sb.append(hexString);
                            i++;
                            objectOutputStream = hexString;
                        }
                        string = sb.toString();
                    } catch (IOException e2) {
                        e = e2;
                        Log.d(SerializableCookie.j, "IOException in encodeCookie", e);
                        if (objectOutputStream != 0) {
                            try {
                                objectOutputStream.close();
                            } catch (IOException e3) {
                                Log.d(SerializableCookie.j, "Stream not closed in encodeCookie", e3);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r5 = objectOutputStream;
                    if (r5 != 0) {
                        try {
                            r5.close();
                        } catch (IOException e4) {
                            Log.d(SerializableCookie.j, "Stream not closed in encodeCookie", e4);
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                objectOutputStream = 0;
            } catch (Throwable th2) {
                th = th2;
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
            editorEdit.putString(strB, string);
        }
        editorEdit.commit();
    }

    public static String b(Cookie cookie) {
        StringBuilder sb = new StringBuilder();
        sb.append(cookie.k ? Constants.SCHEME : "http");
        sb.append("://");
        sb.append(cookie.i);
        sb.append(cookie.j);
        sb.append("|");
        sb.append(cookie.f);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x001d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.ObjectInputStream] */
    public List<Cookie> c() throws Throwable {
        ?? r5;
        ArrayList arrayList = new ArrayList(this.a.getAll().size());
        Iterator<Map.Entry<String, ?>> it = this.a.getAll().entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next().getValue();
            new SerializableCookie();
            int length = str.length();
            byte[] objectInputStream = new byte[length / 2];
            for (int i = 0; i < length; i += 2) {
                objectInputStream[i / 2] = (byte) (Character.digit(str.charAt(i + 1), 16) + (Character.digit(str.charAt(i), 16) << 4));
            }
            ?? r4 = 0;
            cookie = null;
            cookie = null;
            cookie = null;
            Cookie cookie = null;
            try {
                try {
                    objectInputStream = new ObjectInputStream(new ByteArrayInputStream(objectInputStream));
                    try {
                        cookie = ((SerializableCookie) objectInputStream.readObject()).k;
                        r5 = objectInputStream;
                    } catch (IOException e) {
                        e = e;
                        Log.d(SerializableCookie.j, "IOException in decodeCookie", e);
                        r5 = objectInputStream;
                        if (objectInputStream != 0) {
                        }
                        if (cookie != null) {
                            arrayList.add(cookie);
                        }
                    } catch (ClassNotFoundException e2) {
                        e = e2;
                        Log.d(SerializableCookie.j, "ClassNotFoundException in decodeCookie", e);
                        if (objectInputStream != 0) {
                            r5 = objectInputStream;
                        }
                        if (cookie != null) {
                            arrayList.add(cookie);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r4 = objectInputStream;
                    if (r4 != 0) {
                        try {
                            r4.close();
                        } catch (IOException e3) {
                            Log.d(SerializableCookie.j, "Stream not closed in decodeCookie", e3);
                        }
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                objectInputStream = 0;
            } catch (ClassNotFoundException e5) {
                e = e5;
                objectInputStream = 0;
            } catch (Throwable th2) {
                th = th2;
                if (r4 != 0) {
                    r4.close();
                }
                throw th;
            }
            try {
                r5.close();
            } catch (IOException e6) {
                Log.d(SerializableCookie.j, "Stream not closed in decodeCookie", e6);
            }
            if (cookie != null) {
                arrayList.add(cookie);
            }
        }
        return arrayList;
    }

    @Override // com.franmontiel.persistentcookiejar.persistence.CookiePersistor
    public void removeAll(Collection<Cookie> collection) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        Iterator<Cookie> it = collection.iterator();
        while (it.hasNext()) {
            editorEdit.remove(b(it.next()));
        }
        editorEdit.commit();
    }
}
