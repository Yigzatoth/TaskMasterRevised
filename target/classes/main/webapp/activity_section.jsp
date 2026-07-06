<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<div class="section">
    <h3>Regular occurrence?</h3>
    <input type="radio" name="isRegular" id="radioRegularYes" value="Yes" onclick="alternarPainelAtividades()" checked> 
    <label for="radioRegularYes">Yes</label>
    
    <input type="radio" name="isRegular" id="radioRegularNo" value="No" onclick="alternarPainelAtividades()"> 
    <label for="radioRegularNo">No</label>
    <br><br>

    <!-- Painel Atividades Regulares -->
    <div id="divRegular" style="display:block;">
        <label for="comboRegularActivity">Regular Activity:</label>
        <select name="activityNameRegular" id="comboRegularActivity">
            <option value="Sport">Sport</option>
            <option value="Art">Art</option>
            <option value="Therapy">Therapy</option>
        </select>
    </div>

    <!-- Painel Atividades Ocasionais -->
    <div id="divOccasional" style="display:none;">
        <label for="comboOccasionalActivity">Occasional Activity:</label>
        <!-- Adicionamos o onchange="verificarOutros()" para disparar o JavaScript -->
        <select name="activityNameOccasional" id="comboOccasionalActivity" onchange="verificarOutros()">
            <option value="Doctor appointment">Doctor appointment</option>
            <option value="Bureaucracy">Bureaucracy</option>
            <option value="Others">Others</option>
        </select>
        
        <!-- Esta é a textarea/input que aparece apenas se escolherem Others -->
        <input type="text" name="activityOthers" id="activityOthersId" 
               style="display:none;" placeholder="Please specify...">
    </div>
</div>