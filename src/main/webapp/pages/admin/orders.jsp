<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div id="body-section" style="display: none">
    <div id="left-menu">
        <ul>
            <li class="active"><a href="" class="shopping-16">Pedidos</a></li>
            <li><a href="FrontControllerServlet?action=products" class="widgets-16">Produtos</a></li>
            <li><a href="FrontControllerServlet?action=clients" class="profile-16">Clientes</a></li>
        </ul>
        <div class="clearfix"></div>
    </div>
    <div id="content-container">
        <div id="content">
            <div>
                <div class="box-element">
                    <div class="box-head"><span class="forms-16"></span><h3 id="boxText">Adicionar Pedido</h3><a href="" class="collapsable"></a></div>
                    <div class="box-content no-padding">
                        <form id="order-form" method="" action="" class="i-validate">
                            <fieldset>
                                <section>
                                    <div class="section-left-s">
                                        <label for="select">Cliente</label>
                                    </div>
                                    <div class="section-right">                                
                                        <div class="section-input">
                                            <select id="cmbCli" name="cmbCli" data-placeholder="escolha um cliente..." class="i-select required" tabindex="1">
                                                <option value=""></option>
                                                <c:forEach var="c" items="${listaCli}">
                                                    <option value="${c.idCliente}">${c.cpf_cnpj} (${c.nome})</option>
                                                </c:forEach>
                                            </select>
                                        </div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="select">Produto</label> 
                                    </div>    
                                    <div class="section-right">
                                        <div class="section-input">
                                            <select id="cmbProd" name="cmbProd" data-placeholder="escolha um produto..." class="i-select" tabindex="1">
                                                <option value=""></option>
                                                <c:forEach var="p" items="${listaProd}">
                                                    <option value="${p.idProduto}" preco="${p.preco}" qtde="${p.estoque.qtdeDisp}">${p.nome} (${p.preco})</option>
                                                </c:forEach>
                                            </select>
                                        </div>
                                    </div>
                                    <div class="section-left-s">
                                        <label for="textQtde">Qtde.</label>
                                    </div>                                  
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="qtde" id="textQtde" class="i-text"></input></div>
                                    </div>
                                    <input id="adcProduto" type="button" class="i-button no-margin" value="+">
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="select">Itens escolhidos</label>
                                    </div>                                  
                                    <div class="section-right">                                       
                                        <div class="section-input">
                                            <div class="chzn-container chzn-container-multi" style="width: 360px;">
                                                <ul class="chzn-choices"></ul>
                                            </div>
                                        </div>
                                    </div> 
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label>Valor Parcial</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input"><input id="txtValParcial" type="text" disabled class="i-text" value="0"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <input type="button" style="display:none" id="addBackBtn" class="i-button no-margin" value="<--" />
                                    <input type="submit" id="" class="i-button no-margin" value="Salvar" />
                                </section>
                            </fieldset>
                            <fieldset style="display:none">
                                <section>
                                    <div class="section-left-s">
                                        <label for="select">Forma de Pagamento</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input">
                                            <select id="cmbPagto" name="cmbPagto" data-placeholder="escolha uma forma de pagamento..." class="i-select" tabindex="1">
                                                <option value=""></option>
                                                <c:forEach var="p" items="${listaPagtos}">
                                                    <option value="${p.idForma}">${p.nome}</option>
                                                </c:forEach>
                                            </select>
                                        </div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label>Valor Total</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input"><input id="txtValTotal" type="text" disabled class="i-text"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <input type="button" id="backFinal" class="i-button no-margin" value="<--">
                                    <input type="submit" class="i-button no-margin" value="Finalizar">
                                </section>
                            </fieldset>
                            <input type="hidden" name="itens" id="itens">
                            <input type="hidden" name="id" id="idPedido">
                            <input type="hidden" name="action" id="action" value="addOrder">
                        </form>
                    </div>
                </div>
                <div class="clearfix"></div>
                <div class="box-holder-one-half">
                    <div class="box-element first">
                        <div class="box-head"><span class="shopping-16"></span><h3>Pedidos pendentes</h3><a href="" class="collapsable"></a></div>
                        <div class="box-content no-padding">
                            <fieldset>
                                <c:forEach var="o" items="${listaPendentes}">
                                    <section class="orders" id="${o.idPedido}" total="${o.valTotal}">
                                        <span class="h"><a class="finalOrder">Finalizar</a></span>
                                        <span class="h"><a class="editOrder">Editar</a></span>
                                        <h4>Pedido nr. ${o.idPedido}</h4>
                                        <div class="left">
                                            <div class="orders-icon"></div>
                                        </div>
                                        <div class="data-container">
                                            <div class="data">Valor <span class="state">${o.valTotal}</span></div>
                                            <div class="data">Cliente: <b>${o.cliente.nome}</b> <span class="contact">${o.cliente.email}</span></div>
                                        </div>
                                        <div class="clearfix"></div>
                                    </section>
                                </c:forEach>
                            </fieldset>
                        </div>
                    </div>
                </div>
                <div class="box-holder-one-half">
                    <div class="box-element last">
                        <div class="box-head"><span class="shopping-16"></span><h3>Pedidos finalizados</h3><a href="" class="collapsable"></a></div>
                        <div class="box-content no-padding">
                            <fieldset>
                                <c:forEach var="o" items="${listaFinal}">
                                    <section class="orders" id="${o.idPedido}" total="${o.valTotal}">
                                        <h4>Pedido nr. ${o.idPedido}</h4>
                                        <div class="left">
                                            <div class="orders-icon"></div>
                                        </div>
                                        <div class="data-container">
                                            <div class="data">Valor <span class="state">${o.valTotal}</span></div>
                                            <div class="data">Cliente: <b>${o.cliente.nome}</b> <span class="contact">${o.cliente.email}</span></div>
                                        </div>
                                        <div class="clearfix"></div>
                                    </section>
                                </c:forEach>
                            </fieldset>
                        </div>
                    </div>
                </div>
                <div class="clearfix"></div>
            </div>
        </div>
    </div>
    <div class="clearfix"></div>
</div>