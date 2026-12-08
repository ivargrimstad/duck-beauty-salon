<#ftl output_format="HTML">
<#import "layout.ftl" as layout>
<@layout.page>
  <#if confirmation??><div class="alert success">🦆 ${confirmation}</div></#if>
  <h1>The appointment book</h1>
  <p>${appointments?size} ducks in the book, newest first.</p>
  <div class="table-wrap">
    <table>
      <thead>
        <tr><th>#</th><th>Duck</th><th>Treatment</th><th>Stylist</th><th>When</th><th>Feathers</th><th>Booked via</th></tr>
      </thead>
      <tbody>
        <#list appointments as a>
          <tr>
            <td>${a.number}</td>
            <td>
              <strong>${a.duckName}</strong>
              <span class="sub">${a.species}<#if a.extraFluffy> · extra fluffy ☁️</#if></span>
              <#if a.withNotes><span class="sub">“${a.notes}”</span></#if>
            </td>
            <td>${a.treatment.emoji} ${a.treatment.name}</td>
            <td>${a.stylist.name}</td>
            <td>${a.day}<span class="sub">${a.slot}</span></td>
            <td>${a.featherCount}</td>
            <td>${a.bookedWith}</td>
          </tr>
        <#else>
          <tr><td colspan="7">No ducks booked yet. The pond is quiet.</td></tr>
        </#list>
      </tbody>
    </table>
  </div>
  <p><a class="button" href="${base}/book">Book another duck</a></p>
</@layout.page>
