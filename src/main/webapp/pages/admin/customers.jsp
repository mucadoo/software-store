<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div id="body-section" style="display: none">
    <div id="left-menu">
        <ul>
            <li><a href="FrontControllerServlet?action=orders" class="shopping-16">Orders</a></li>
            <li><a href="FrontControllerServlet?action=products" class="widgets-16">Products</a></li>
            <li class="active"><a href="" class="profile-16">Customers</a></li>
        </ul>
        <div class="clearfix"></div>
    </div>
    <div id="content-container">
        <div id="content">
            <div>
                <div class="box-element">
                    <div class="box-head"><span class="widgets-16"></span><h3>Client List</h3><a href="" class="collapsable"></a></div>
                    <div class="box-content no-padding grey-bg">
                        <table cellpadding="0" cellspacing="0" border="0" class="display" id="datatable">
                            <thead>
                            <tr>
                                <th>Name</th>
                                <th>Phone</th>
                                <th>Email</th>
                                <th>CPF/CNPJ</th>
                                <th></th>
                                <th></th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach var="c" items="${customerList}">
                                <tr id="${c.customerId}">
                                    <td class="center">${c.name}</td>
                                    <td class="center">${c.phone}</td>
                                    <td class="center">${c.email}</td>
                                    <td class="center">${c.taxId}</td>
                                    <td class="center"><a class="editClient">Edit</a></td>
                                    <td class="center"><a class="delClient">Delete</a></td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                        <div class="clearfix"></div>
                    </div>
                </div>
                <div class="box-element">
                    <div class="box-head"><span class="forms-16"></span><h3 id="boxText">Add Client</h3><a href="" class="collapsable"></a></div>
                    <div class="box-content no-padding">
                        <form id="client-form" method="" action="" class="i-validate">
                            <fieldset>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textName">Name</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="name" id="textName" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <div class="section-left-s">
                                        <label for="textPhone">Phone</label>
                                    </div>
                                    <div class="section-right">
                                        <div class="section-input"><input type="text" name="phone" id="textPhone" class="i-text required"></input></div>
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
                                        <div class="section-input"><input type="text" name="cpfCnpj" id="textCpfCnpj" class="i-text required"></input></div>
                                    </div>
                                    <div class="clearfix"></div>
                                </section>
                                <section>
                                    <input type="button" style="display:none" id="addBackBtn" class="i-button no-margin" value="<--" />
                                    <input type="submit" id="" class="i-button no-margin" value="Save" />
                                </section>
                                <input type="hidden" name="id" id="customerId" value="">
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
