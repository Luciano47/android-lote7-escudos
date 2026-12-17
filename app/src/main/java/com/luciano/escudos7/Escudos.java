package com.luciano.escudos7;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** Lote 7: estudo do Android Studio no Linux + escudos contra golpe no celular.
 *  Logica pura em Java (sem Android), para testar 100/100 fora do aparelho.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}

    public static final class Mosca {
        private final String assinatura;
        private int anomalias = 0;
        public Mosca(String conteudoProtegido) { this.assinatura = sha256(conteudoProtegido); }
        public boolean integro(String conteudoAtual) { return assinatura.equals(sha256(conteudoAtual)); }
        public boolean ovoArmadilha(String conteudoAtual) {
            if (integro(conteudoAtual)) return false;
            anomalias++; return true;
        }
        public int anomalias() { return anomalias; }
    }

    public static String sha256(String s) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x));
            return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    static String norm(String s) { return s == null ? "" : s.trim().toLowerCase(Locale.ROOT); }

    // 1) Guia Android Studio Linux: ordem certa clone -> Sync -> Run
    public static int passoGuia(String passo) {
        return switch (norm(passo)) {
            case "abrir studio" -> 1;
            case "project from version control" -> 2;
            case "colar link do lote" -> 3;
            case "clone" -> 4;
            case "esperar sync" -> 5;
            case "escolher aparelho" -> 6;
            case "run" -> 7;
            default -> 0;
        };
    }
    public static boolean ordemCerta(String antes, String depois) {
        int a = passoGuia(antes), d = passoGuia(depois);
        return a > 0 && d == a + 1;
    }

    // 2) Ler Erro do Build: classifica o erro pra saber o que mandar pra corrigir
    public static String tipoErro(String erro) {
        String e = norm(erro);
        if (e.isEmpty()) return "sem erro";
        if (e.contains("sync failed") || e.contains("gradle")) return "sync";
        if (e.contains("sdk") || e.contains("platform")) return "sdk";
        if (e.contains("device") || e.contains("emulator") || e.contains("aparelho")) return "aparelho";
        if (e.contains("cannot find symbol") || e.contains("error:")) return "codigo";
        return "outro";
    }

    // 3) Emulador ou Celular: aparelho pronto pra Run
    public static boolean aparelhoPronto(String tipo, boolean ligado, boolean depuracaoUsb) {
        String t = norm(tipo);
        if (t.equals("emulador")) return ligado;
        if (t.equals("celular")) return ligado && depuracaoUsb;
        return false;
    }

    // 4) Escudo Golpe Pix: urgencia + chave nova / pedido de segredo = risco
    public static int riscoPix(boolean urgencia, boolean chaveNova, boolean pedeSegredo, boolean valorAlto) {
        int r = 0;
        if (urgencia) r += 30;
        if (chaveNova) r += 30;
        if (pedeSegredo) r += 25;
        if (valorAlto) r += 15;
        return r;
    }
    public static boolean bloquearPix(int risco) { return risco >= 50; }

    // 5) Escudo WhatsApp: codigo de verificacao nunca se passa pra ninguem
    public static boolean pedidoPerigosoWhats(String mensagem) {
        String m = norm(mensagem);
        return m.contains("codigo de verificacao") || m.contains("código de verificação")
            || m.contains("me passa o codigo") || m.contains("me passa o código")
            || m.contains("troquei de numero") || m.contains("troquei de número");
    }

    // 6) Escudo QR Code: link escondido atras do QR precisa conferir o dominio
    public static boolean qrSeguro(String url) {
        String u = norm(url);
        if (!u.startsWith("https://")) return false;
        String host = u.substring(8).split("/")[0].split(":")[0];
        return host.equals("github.com") || host.endsWith(".github.io")
            || host.equals("gov.br") || host.endsWith(".gov.br");
    }

    // 7) Escudo E-mail: anexo executavel ou disfarçado = bloquear
    public static boolean anexoPerigoso(String nome) {
        String n = norm(nome);
        return n.endsWith(".exe") || n.endsWith(".scr") || n.endsWith(".bat")
            || n.endsWith(".pdf.exe") || n.endsWith(".zip.exe") || n.endsWith(".js");
    }

    // 8) Escudo Atualizacao: versao antiga conhecida vulneravel = atualizar ja
    public static boolean precisaAtualizar(int versaoAtual, int versaoSegura) {
        return versaoSegura > 0 && versaoAtual < versaoSegura;
    }

    // 9) Escudo Download: so oficial, https e hash conferindo
    public static boolean downloadSeguro(String url, boolean hashConfere) {
        String u = norm(url);
        if (!u.startsWith("https://")) return false;
        String host = u.substring(8).split("/")[0].split(":")[0];
        boolean oficial = host.equals("github.com") || host.equals("developer.android.com")
            || host.equals("app.netlify.com") || host.equals("netlify.com");
        return oficial && hashConfere;
    }

    // 10) Estudo em Lotes: um lote por vez, erro anotado, avanca so depois do Run
    public static boolean podeAvancarLote(boolean runOk, boolean erroAnotado, boolean erroAberto) {
        return runOk && erroAnotado && !erroAberto;
    }
    public static int lotesRestantes(int totalLotes, int lotesProntos) {
        return Math.max(0, totalLotes - lotesProntos);
    }

    public static String demonstracao() {
        Mosca mosca = new Mosca("lote7");
        return "1. Guia Studio Linux: Clone antes do Sync " + ordemCerta("clone", "esperar sync") + "\n"
            + "2. Ler Erro Build: sync failed = " + tipoErro("Gradle sync failed") + "\n"
            + "3. Emulador pronto " + aparelhoPronto("emulador", true, false) + "\n"
            + "4. Escudo Pix: risco " + riscoPix(true, true, false, false) + " bloquear " + bloquearPix(60) + "\n"
            + "5. Escudo WhatsApp: pedido de codigo perigoso " + pedidoPerigosoWhats("me passa o codigo") + "\n"
            + "6. Escudo QR: github seguro " + qrSeguro("https://github.com/Luciano47") + "\n"
            + "7. Escudo E-mail: fatura.pdf.exe perigoso " + anexoPerigoso("fatura.pdf.exe") + "\n"
            + "8. Atualizacao: versao 1 < segura 2 " + precisaAtualizar(1, 2) + "\n"
            + "9. Download oficial com hash " + downloadSeguro("https://developer.android.com/studio", true) + "\n"
            + "10. Estudo em lotes: avanca apos Run " + podeAvancarLote(true, true, false) + "\n\n"
            + "Mosca Imune ativa, integro: " + mosca.integro("lote7");
    }
}
