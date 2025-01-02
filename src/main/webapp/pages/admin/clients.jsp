<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div id="body-section" style="display: none">
    <div id="left-menu">
        <ul>
            <li><a href="FrontControllerServlet?action=orders" class="shopping-16">Pedidos</a></li>
            <li><a href="FrontControllerServlet?action=products" class="widgets-16">Produtos</a></li>
            <li class="active"><a href="" class="profile-16">Clientes</a></li>
        </ul>
        <div class="clearfix"></div>
    </div>
    <div id="content-container">
        <div id="content">
            <div>
                <div class="box-element">
                    <div class="box-head"><span class="widgets-16"></span><h3>Lista de Clientes</h3><a href="" class="collapsable"></a></div>
                    <div class="box-content no-padding grey-bg">
                        <table cellpadding="0" cellspacing="0" border="0" class="display" id="datatable">
                            <thead>
                                <tr>
                                    <th>Nome</th>
                                    <th>Telefone</th>
                                    <th>Email</th>
                                    <th>CPF/CNPJ</th>
                                    <th></th>
                                    <th></th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="c" items="${lista}">
                                    <tr id="${c.idCliente}">
                                        <td class="center">${c.nome}</td>
                                        <td class="center">${c.telefone}</td>
                                        <td class="center">${c.email}</td>
                                        <td class="center">${c.cpf_cnpj}</td>
                                        <td class="center"><a class="editClient">Editar</a></td>
                                        <td class="center"><a class="delClient">Apagar</a></td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <div class="clearfix"></div>
                    </div>
                </div>
                <div class="box-element">
                    <div class="box-head"><span class="forms-16"></span><h3 id="boxText">Adicionar Cliente</h3><a href="" class="collapsable"></a></div>
                    <div class="box-content no-padding">
                        <form id="client-form" method="" action="" class="i-validate">
                            <fieldset>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textNome">Nome</label>
                                    </div>                                  
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="nome" id="textNome" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section> 
                                <section>
                                    <div class="section-left-s">
                                        <label for="textTelefone">Telefone</label>
                                    </div>                                  
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="tel" id="textTelefone" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textEmail">Email</label>
                                    </div>                                  
                                    <div class="section-right">
                                        <div class="section-input"><input type="email" name="email" id="textEmail" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textCpfCnpj">CPF/CNPJ</label>
                                    </div>     
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="cpf_cnpj" id="textCpfCnpj" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <input type="button" style="display:none" id="addBackBtn" class="i-button no-margin" value="<--" />
                                    <input type="submit" id="" class="i-button no-margin" value="Salvar" />
                                </section>
                                <input type="hidden" name="id" id="idCliente" value="">
                                <input type="hidden" name="action" id="action" value="addClient">
                            </fieldset>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <div class="clearfix"></div>
</div>