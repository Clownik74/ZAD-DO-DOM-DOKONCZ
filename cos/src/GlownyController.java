import javax.swing.*;


public class GlownyController {
    private GlownyView view;
    private UzytkownikModel model;


    public GlownyController(GlownyView view, UzytkownikModel model) {
        this.view = view;
        this.model = model;


        view.btnZaloguj.addActionListener(e -> uruchomLogowanie());
    }


    private void uruchomLogowanie() {
        String login = view.poleLogin.getText();
        String haslo = new String(view.poleHaslo.getPassword());


        SwingWorker<Boolean, Void> worker = new SwingWorker<>() {
            @Override
            protected Boolean doInBackground() {
                view.btnZaloguj.setEnabled(false);
                view.lblStatus.setText("Trwa weryfikacja danych...");
                return model.walidujLogowanie(login, haslo);
            }


            @Override
            protected void done() {
                view.btnZaloguj.setEnabled(true);
                try {
                    boolean wynik = get();
                    if (wynik) {
                        view.lblStatus.setText("Logowanie pomyślne!");
                    } else {
                        view.lblStatus.setText("Błędny login lub hasło!");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    view.lblStatus.setText("Wystąpił błąd!");
                }
            }
        };


        worker.execute();
    }
}