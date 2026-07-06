<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<div class="section">
    <h3>Aprox Duration</h3>
    <select name="duration" id="durationId">
        <% for(int i=30; i<=480; i+=30) { %>
            <option value="<%=i%>"><%=i/60%>h <%=i%60%>m</option>
        <% } %>
    </select>
</div>