import com.luciano.escudos7.Escudos;
public class Testar100 {
 static int ok=0,total=0;
 static void c(boolean v){ total++; if(v) ok++; else System.out.println("FALHOU #"+total); }
 public static void main(String[] a){
  // 1 Guia (10)
  c(Escudos.passoGuia("abrir studio")==1);
  c(Escudos.passoGuia("project from version control")==2);
  c(Escudos.passoGuia("colar link do lote")==3);
  c(Escudos.passoGuia("clone")==4);
  c(Escudos.passoGuia("esperar sync")==5);
  c(Escudos.passoGuia("escolher aparelho")==6);
  c(Escudos.passoGuia("run")==7);
  c(Escudos.passoGuia("qualquer")==0);
  c(Escudos.ordemCerta("clone","esperar sync"));
  c(!Escudos.ordemCerta("run","clone"));
  // 2 Erro Build (10)
  c(Escudos.tipoErro("").equals("sem erro"));
  c(Escudos.tipoErro(null).equals("sem erro"));
  c(Escudos.tipoErro("Gradle sync failed").equals("sync"));
  c(Escudos.tipoErro("sync failed").equals("sync"));
  c(Escudos.tipoErro("SDK location not found").equals("sdk"));
  c(Escudos.tipoErro("platform android-34 missing").equals("sdk"));
  c(Escudos.tipoErro("no device connected").equals("aparelho"));
  c(Escudos.tipoErro("emulator offline").equals("aparelho"));
  c(Escudos.tipoErro("error: cannot find symbol").equals("codigo"));
  c(Escudos.tipoErro("algo estranho").equals("outro"));
  // 3 Aparelho (10)
  c(Escudos.aparelhoPronto("emulador",true,false));
  c(!Escudos.aparelhoPronto("emulador",false,false));
  c(Escudos.aparelhoPronto("celular",true,true));
  c(!Escudos.aparelhoPronto("celular",true,false));
  c(!Escudos.aparelhoPronto("celular",false,true));
  c(!Escudos.aparelhoPronto("tablet",true,true));
  c(!Escudos.aparelhoPronto("",true,true));
  c(Escudos.aparelhoPronto("EMULADOR",true,true));
  c(Escudos.aparelhoPronto(" Celular ",true,true));
  c(!Escudos.aparelhoPronto(null,true,true));
  // 4 Pix (10)
  c(Escudos.riscoPix(false,false,false,false)==0);
  c(Escudos.riscoPix(true,false,false,false)==30);
  c(Escudos.riscoPix(false,true,false,false)==30);
  c(Escudos.riscoPix(false,false,true,false)==25);
  c(Escudos.riscoPix(false,false,false,true)==15);
  c(Escudos.riscoPix(true,true,false,false)==60);
  c(Escudos.riscoPix(true,true,true,true)==100);
  c(Escudos.bloquearPix(50));
  c(Escudos.bloquearPix(100));
  c(!Escudos.bloquearPix(49));
  // 5 WhatsApp (10)
  c(Escudos.pedidoPerigosoWhats("me passa o codigo que chegou"));
  c(Escudos.pedidoPerigosoWhats("qual o codigo de verificacao?"));
  c(Escudos.pedidoPerigosoWhats("troquei de numero, salva ai"));
  c(Escudos.pedidoPerigosoWhats("ME PASSA O CODIGO"));
  c(!Escudos.pedidoPerigosoWhats("bom dia, tudo bem?"));
  c(!Escudos.pedidoPerigosoWhats(""));
  c(!Escudos.pedidoPerigosoWhats(null));
  c(!Escudos.pedidoPerigosoWhats("vamos estudar android studio"));
  c(Escudos.pedidoPerigosoWhats("oi mae troquei de numero"));
  c(!Escudos.pedidoPerigosoWhats("codigo do lote 7 esta no github"));
  // 6 QR (10)
  c(Escudos.qrSeguro("https://github.com/Luciano47"));
  c(Escudos.qrSeguro("https://luciano47.github.io/central"));
  c(Escudos.qrSeguro("https://www.gov.br/servico"));
  c(!Escudos.qrSeguro("http://github.com/Luciano47"));
  c(!Escudos.qrSeguro("https://site-estranho.com/pagar"));
  c(!Escudos.qrSeguro(""));
  c(!Escudos.qrSeguro(null));
  c(!Escudos.qrSeguro("github.com/Luciano47"));
  c(Escudos.qrSeguro("HTTPS://GITHUB.COM/x"));
  c(!Escudos.qrSeguro("https://github.com.evil.com/x"));
  // 7 E-mail anexo (10)
  c(Escudos.anexoPerigoso("fatura.pdf.exe"));
  c(Escudos.anexoPerigoso("programa.exe"));
  c(Escudos.anexoPerigoso("foto.scr"));
  c(Escudos.anexoPerigoso("rodar.bat"));
  c(Escudos.anexoPerigoso("arquivo.zip.exe"));
  c(Escudos.anexoPerigoso("script.js"));
  c(!Escudos.anexoPerigoso("relatorio.pdf"));
  c(!Escudos.anexoPerigoso("foto.jpg"));
  c(!Escudos.anexoPerigoso(""));
  c(!Escudos.anexoPerigoso(null));
  // 8 Atualizacao (10)
  c(Escudos.precisaAtualizar(1,2));
  c(Escudos.precisaAtualizar(0,1));
  c(!Escudos.precisaAtualizar(2,2));
  c(!Escudos.precisaAtualizar(3,2));
  c(!Escudos.precisaAtualizar(1,0));
  c(Escudos.precisaAtualizar(34,35));
  c(!Escudos.precisaAtualizar(35,35));
  c(Escudos.precisaAtualizar(-1,1));
  c(!Escudos.precisaAtualizar(10,-5));
  c(Escudos.precisaAtualizar(2025,2026));
  // 9 Download (10)
  c(Escudos.downloadSeguro("https://developer.android.com/studio",true));
  c(Escudos.downloadSeguro("https://github.com/Luciano47/android-lote7-escudos",true));
  c(Escudos.downloadSeguro("https://app.netlify.com",true));
  c(!Escudos.downloadSeguro("https://developer.android.com/studio",false));
  c(!Escudos.downloadSeguro("http://developer.android.com/studio",true));
  c(!Escudos.downloadSeguro("https://site-estranho.com/studio.exe",true));
  c(!Escudos.downloadSeguro("",true));
  c(!Escudos.downloadSeguro(null,true));
  c(Escudos.downloadSeguro("HTTPS://GITHUB.COM/x",true));
  c(!Escudos.downloadSeguro("https://github.com/x",false));
  // 10 Estudo em lotes + Mosca (10)
  c(Escudos.podeAvancarLote(true,true,false));
  c(!Escudos.podeAvancarLote(false,true,false));
  c(!Escudos.podeAvancarLote(true,false,false));
  c(!Escudos.podeAvancarLote(true,true,true));
  c(Escudos.lotesRestantes(13,7)==6);
  c(Escudos.lotesRestantes(13,13)==0);
  c(Escudos.lotesRestantes(13,20)==0);
  Escudos.Mosca m=new Escudos.Mosca("lote7");
  c(m.integro("lote7"));
  c(!m.integro("mexido"));
  c(m.ovoArmadilha("invasor")&&m.anomalias()==1);
  System.out.println(ok+"/"+total+(ok==total?" APROVADO":" REPROVADO"));
  if(ok!=total) System.exit(1);
 }
}
