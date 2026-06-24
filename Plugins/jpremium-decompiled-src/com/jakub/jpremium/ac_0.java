/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jakub.jpremium.aC
 */
package com.jakub.jpremium;

import com.jakub.jpremium.aC;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Base64;
import java.util.Set;

/*
 * Renamed from com.jakub.jpremium.aC
 */
public final class ac_0
extends Enum<ac_0> {
    public static final /* enum */ ac_0 ASM = new ac_0("org{}ow2{}asm", "asm", "9.7", "rfRtXjSUC98Ujs3Sap7o7qlElqcgNP9xQQZrPupcTp0=", new a[0]);
    public static final /* enum */ ac_0 ASM_COMMONS = new ac_0("org{}ow2{}asm", "asm-commons", "9.7", "OJvCR5WOBJ/JoECNOYySxtNwwYA1EgOV1Muh2dkwS3o=", new a[0]);
    public static final /* enum */ ac_0 JAR_RELOCATOR = new ac_0("me{}lucko", "jar-relocator", "1.7", "b30RhOF6kHiHl+O5suNLh/+eAr1iOFEFLXhwkHHDu4I=", new a[0]);
    public static final /* enum */ ac_0 SLF4J_API = new ac_0("org{}slf4j", "slf4j-api", "2.0.16", "oSV43eG6AL2bgW04iguHmSjQC6s8g8JA9wE79BlsV5o=", new a[0]);
    public static final /* enum */ ac_0 SLF4J_SIMPLE = new ac_0("org{}slf4j", "slf4j-simple", "2.0.16", "7/wyAYZYvqCdHgjH0QYMytRsCGlg9YPQfdf/6cEXKkc=", new a[0]);
    public static final /* enum */ ac_0 SQLITE_DRIVER = new ac_0("org{}xerial", "sqlite-jdbc", "3.46.0.1", "NUEGZh3+r3IWRYEZ4r6crEahCEMnzF7uAgKRaDcAbh4=", new a[0]);
    public static final /* enum */ ac_0 MYSQL_DRIVER = new ac_0("com{}mysql", "mysql-connector-j", "9.0.0", "oiHEEGt/5opFkSzb+DUfG0OtPFOkPDvJZhgcwU+G+jA=", a.a("com{}mysql"));
    public static final /* enum */ ac_0 MARIADB_DRIVER = new ac_0("org{}mariadb{}jdbc", "mariadb-java-client", "3.4.1", "9g5LKC8fS9t08KJkNrpweKXkgLb2cC9qe0XZul5gSiQ=", a.a("org{}mariadb"));
    public static final /* enum */ ac_0 POSTGRESQL_DRIVER = new ac_0("org{}postgresql", "postgresql", "42.7.3", "omRMv7obqhRf9+jI71gqbu16fsTKeS9/BUEivex1Ymg=", a.a("org{}postgresql"));
    public static final /* enum */ ac_0 HIKARI_CP = new ac_0("com{}zaxxer", "HikariCP", "5.1.0", "pHpu5iN5aU7lLDADbwkxty+a7iqAHVkDQe2CvYOeITQ=", a.a("com{}zaxxer{}hikari"));
    public static final /* enum */ ac_0 CAFFEINE_CACHE = new ac_0("com.github.ben-manes.caffeine", "caffeine", "3.1.8", "fdFfnfG+I4/6o2fOb1VnN6iAMd5ClNrRju9XxHTd8dM=", a.a("com{}github{}benmanes{}caffeine"));
    public static final /* enum */ ac_0 JAKARTA_ACTIVATION = new ac_0("com{}sun{}activation", "jakarta{}activation", "2.0.1", "ueJLfdbgdJVWLqllMb4xMMltuk144d/Yitu96/QzKHE=", a.a("jakarta"), a.a("com{}sun{}activation"));
    public static final /* enum */ ac_0 JAKARTA_MAIL = new ac_0("com{}sun{}mail", "jakarta{}mail", "2.0.1", "iYi9veki7hc9txeeIzk90iWPO2T3CPQQguA/DgSUzCM=", a.a("jakarta"), a.a("com{}sun{}mail"));
    private static final String FILENAME_FORMAT = "%s-%s.jar";
    private static final String REPOSITORY_FORMAT = "%s/%s/%s/%s-%s.jar";
    private static final String RELOCATION_FORMAT = "com.jakub.jpremium.library.%s";
    private final String filename;
    private final String repository;
    private final Set<a> relocations;
    private final byte[] checksum;
    private static final /* synthetic */ ac_0[] $VALUES;

    public static ac_0[] values() {
        return (ac_0[])$VALUES.clone();
    }

    public static ac_0 valueOf(String string) {
        return Enum.valueOf(ac_0.class, string);
    }

    public String a() {
        return this.filename;
    }

    public String b() {
        return this.repository;
    }

    public Set<a> c() {
        return this.relocations;
    }

    public byte[] d() {
        return this.checksum;
    }

    private ac_0(String string2, String string3, String string4, String string5, a ... aArray) {
        this.filename = String.format(FILENAME_FORMAT, ac_0.a(string3), string4);
        this.repository = String.format(REPOSITORY_FORMAT, ac_0.a(string2).replace(".", "/"), ac_0.a(string3), string4, ac_0.a(string3), string4);
        this.checksum = Base64.getDecoder().decode(string5);
        this.relocations = Set.of(aArray);
    }

    private static String a(String string) {
        return string.replace("{}", ".");
    }

    private static /* synthetic */ ac_0[] e() {
        return new ac_0[]{ASM, ASM_COMMONS, JAR_RELOCATOR, SLF4J_API, SLF4J_SIMPLE, SQLITE_DRIVER, MYSQL_DRIVER, MARIADB_DRIVER, POSTGRESQL_DRIVER, HIKARI_CP, CAFFEINE_CACHE, JAKARTA_ACTIVATION, JAKARTA_MAIL};
    }

    static {
        $VALUES = ac_0.e();
    }

    public record a(String a, String b) {
        public static a a(String string) {
            return new a(aC.a((String)string), String.format(ac_0.RELOCATION_FORMAT, aC.a((String)string)));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "pattern;relocation", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "pattern;relocation", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "pattern;relocation", "a", "b"}, this, object);
        }
    }
}

