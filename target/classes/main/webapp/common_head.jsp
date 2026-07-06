<%@ page import="GuiFormulario.Design.GuiConstants" %>
<%
    // Konvertiert java.awt.Color in CSS RGB-Strings
    String bgNeon = "rgb(" + GuiConstants.COLOR_NEON_PURPLE.getRed() + "," + GuiConstants.COLOR_NEON_PURPLE.getGreen() + "," + GuiConstants.COLOR_NEON_PURPLE.getBlue() + ")";
    String colorPrimary = "rgb(" + GuiConstants.COLOR_PRIMARY.getRed() + "," + GuiConstants.COLOR_PRIMARY.getGreen() + "," + GuiConstants.COLOR_PRIMARY.getBlue() + ")";
    String colorTextMain = "rgb(" + GuiConstants.COLOR_TEXT_MAIN.getRed() + "," + GuiConstants.COLOR_TEXT_MAIN.getGreen() + "," + GuiConstants.COLOR_TEXT_MAIN.getBlue() + ")";
%>
<style>
@font-face {
    font-family: 'PinkDaisyFont';
    src: url('resources/fonts/Pink Daisy.ttf') format('truetype');
}

body {
    font-family: 'PinkDaisyFont', Arial, sans-serif;
    background-image: url('resources/images/Fundo2.png');
    background-size: cover;
    background-attachment: fixed;
    padding: 20px;
    color: <%= colorPrimary %>;
}

h1, h2, h3 {
    color: <%= colorPrimary %>;
}

/* Stil für Formular-Sektionen */
.section {
    background: rgba(255, 255, 255, 0.8);
    padding: 15px;
    margin-bottom: 15px;
    border-radius: 10px;
    border: 2px solid <%= colorPrimary %>;
}

/* Stil für Tabellen (History) */
table {
    background-color: rgba(255, 255, 255, 0.9);
    border-collapse: collapse;
    width: 100%;
}

th {
    background-color: <%= bgNeon %>;
    color: <%= colorPrimary %>;
    border: 1px solid <%= colorPrimary %>;
}

td {
    border: 1px solid <%= colorPrimary %>;
}

/* Stil für Buttons */
button, input[type="submit"] {
    background-color: <%= bgNeon %>;
    color: <%= colorPrimary %>;
    border: 2px solid <%= colorPrimary %>;
    border-radius: 5px;
    cursor: pointer;
    font-family: 'PinkDaisyFont', Arial, sans-serif;
}

button:hover, input[type="submit"]:hover {
    opacity: 0.8;
}
</style>