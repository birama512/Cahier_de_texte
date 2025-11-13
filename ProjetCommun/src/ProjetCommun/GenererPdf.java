//package ProjetCommun;
//import com.lowagie.text.Document;
//import com.lowagie.text.DocumentException;
//import com.lowagie.text.Font;
//import com.lowagie.text.FontFactory;
//import com.lowagie.text.Image;
//import com.lowagie.text.Paragraph;
//import com.lowagie.text.pdf.PdfWriter;
//
//import java.awt.Desktop;
//import java.io.File;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.List;
//
//public class GenererPdf {
//    public static void genererFichePedagogiquePdf() {
//        Document document = new Document();
//        try {
//            PdfWriter.getInstance(document, new FileOutputStream("C:/Users/Administrator/Downloads/Fiche Pedagogique.pdf"));
//            Font police = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
//            document.open();
//            Image logo = Image.getInstance("src/ressource/images/logo_ut.jpg");
//            Image drapeau = Image.getInstance("src/ressource/images/drapeau.png");
//            logo.scaleToFit(125, 125);
//            logo.setAlignment(Image.ALIGN_LEFT);
//            drapeau.scaleToFit(100, 100);
//            drapeau.setAlignment(Image.ALIGN_RIGHT);
//            drapeau.setAbsolutePosition(450, 700);
//            document.add(logo);
//            document.add(drapeau);
//            Paragraph z = new Paragraph("UNIVERSITE IBA DER THIAM THIES",police);
//            Paragraph p = new Paragraph("Fiche Pedagogique:",police);
//            Paragraph x = new Paragraph(" ");
//            z.setSpacingBefore(-50f);
//            z.setIndentationLeft(150f);
//            p.setSpacingBefore(60f);
//            p.setIndentationLeft(200f);
//            document.add(z);
//            document.add(p);
//            document.add(x);
//            z.setIndentationLeft(40f);
//           
//            List<Enseignant> enseignants = DatabaseManager.getAllEnseignants();
//            for (Enseignant enseignant : enseignants) {
//                Paragraph pEnseignant = new Paragraph(enseignant.getPrenom() + " " + enseignant.getNom());
//                pEnseignant.setSpacingBefore(10);
//                pEnseignant.setSpacingAfter(5);
//                pEnseignant.getFont().setStyle("bold");
//                document.add(pEnseignant);
//                List<Cours> coursList = DatabaseManager.getCoursParEnseignant(enseignant.getId());
//                for (Cours cours : coursList) {
//                    Paragraph pCours = new Paragraph("Cours : " + cours.getTitre());
//                    pCours.setIndentationLeft(20);
//                    pCours.setSpacingAfter(3);
//                    document.add(pCours);
//                    List<Seance> seances = DatabaseManager.getSeancesParCours(cours.getId());
//                    for (Seance s : seances) {
//                        String statut = s.isValide() ? "Validée" : "Non validée";
//                        String contenu = "• " + s.getTitre() + " | " + s.getDate() + " " + s.getHeure() + " | " + statut+" | " +"Contenu: "+s.getContenu();
//                        Paragraph pSeance = new Paragraph(contenu);
//                        pSeance.setIndentationLeft(40);
//                        document.add(pSeance);
//                    }
//                }
//                document.add(new Paragraph("\n"));
//            }
//            String dateHeure = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
//            Paragraph dateParagraphe = new Paragraph("Généré le : " + dateHeure);
//
//            dateParagraphe.setAlignment(Paragraph.ALIGN_RIGHT);
//            dateParagraphe.setSpacingBefore(220f);
//            document.add(dateParagraphe);
//            document.close();
//            File monpdf = new File("C:/Users/Administrator/Downloads/Fiche Pedagogique.pdf");
//            if (monpdf.exists()) {
//                 Desktop.getDesktop().open(monpdf);
//               }
//        } catch (DocumentException | IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
