<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div id="body-section" style="display: none">
    <div id="left-menu">
        <ul>
            <li><a href="FrontControllerServlet?action=orders" class="shopping-16">Pedidos</a></li>
            <li class="active"><a href="" class="widgets-16">Produtos</a></li>
            <li><a href="FrontControllerServlet?action=clients" class="profile-16">Clientes</a></li>
        </ul>
        <div class="clearfix"></div>
    </div>
    <div id="content-container">
        <div id="content">
            <div>
                <div class="box-element">
                    <div class="box-head"><span class="widgets-16"></span><h3>Lista de Produtos</h3><a href="" class="collapsable"></a></div>
                    <div class="box-content no-padding grey-bg">
                        <table cellpadding="0" cellspacing="0" border="0" class="display" id="datatable">
                            <thead>
                                <tr>
                                    <th>Nome</th>
                                    <th>Descrição</th>
                                    <th>Preço</th>
                                    <th>Estoque</th>
                                    <th>Disp.</th>
                                    <th></th>
                                    <th></th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="p" items="${lista}">
                                    <tr id="${p.idProduto}">
                                        <td class="center">${p.nome}</td>
                                        <td class="center">${p.descricao}</td>
                                        <td class="center">${p.preco}</td>
                                        <td class="center">${p.estoque.qtde}</td>
                                        <td class="center">${p.estoque.qtdeDisp}</td>
                                        <td class="center"><a class="editProduct">Editar</a></td>
                                        <td class="center"><a class="delProduct">Apagar</a></td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <div class="clearfix"></div>
                    </div>
                </div>
                <div class="box-element">
                    <div class="box-head"><span class="forms-16"></span><h3 id="boxText">Adicionar Procuto</h3><a href="" class="collapsable"></a></div>
                    <div class="box-content no-padding">
                        <form id="product-form" method="" action="" class="i-validate">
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
                                        <label for="textDesc">Descrição</label>
                                    </div>                                  
                                    <div class="section-right">    
                                        <div class="section-input"><textarea id="textDesc" name="desc" style="overflow: hidden;" class="i-text i-textarea-auto required"></textarea></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textPreco">Preço</label>
                                    </div>                                  
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="preco" id="textPreco" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textEstoque">Qtde. em estoque</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="qtde" id="textEstoque" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <input type="button" style="display:none" id="addBackBtn" class="i-button no-margin" value="<--" />
                                    <input type="submit" id="" class="i-button no-margin" value="Salvar" />
                                </section>
                                <input type="hidden" name="id" id="idProduto" value="">
                                <input type="hidden" name="action" id="action" value="addProduct">
                            </fieldset>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <div class="clearfix"></div>
</div>